(ns ligaspace.state.common.link.events
  (:require [ligaspace.state.common.utils :refer [xhr-default]]
            [re-frame.core :as re-frame]))


(re-frame/reg-event-fx
 ::fetch-link-info
 (fn [{:keys [db]} [_ hash]]
   {:http-xhrio (xhr-default db
                             {:method          :post
                              :suffix-uri (str "links/link-info")
                              :params {:hash hash}
                              :on-success      [::fetch-link-info-success]
                              :on-failure      [::fetch-link-info-failure]})
    :db (-> db
            (assoc-in [:entities :link-info] nil)
            (assoc-in [:failure :fetch-link-info] false)
            (assoc-in [:not-found :fetch-link-info] false)
            (assoc-in [:loading :fetch-link-info] true))}))


(re-frame/reg-event-fx
 ::join-team
 (fn [{:keys [db]} [_ _]]
   (let [hash (get-in db [:entities :link-info :hash])]
     {:http-xhrio (xhr-default db
                               {:method          :post
                                :suffix-uri (str "links/join-team")
                                :params {:hash hash}
                                :on-success      [::join-team-success]
                                :on-failure      [::join-team-failure]})
      :db (-> db
              (assoc-in [:failure :join-team] false)
              (assoc-in [:loading :join-team] true))})))


(re-frame/reg-event-db
 ::fetch-link-info-success
 (fn [db [_ result]]
   (-> db
       (assoc-in [:entities :link-info] result)
       (assoc-in [:failure :fetch-link-info] false)
       (assoc-in [:not-found :fetch-link-info] false)
       (assoc-in [:loading :fetch-link-info] false))))


(re-frame/reg-event-db
 ::fetch-link-info-failure
 (fn [db [_ result]]
   (let [response-code (get-in result [:status])
         not-found-or-failure (fn [db]
                                (if (= 404 response-code)
                                  (assoc-in db [:not-found :fetch-link-info] true)
                                  (assoc-in db [:failure :fetch-link-info] true)))]
     (-> db
         (not-found-or-failure)
         (assoc-in [:loading :fetch-link-info] false)))))


(re-frame/reg-event-fx
 ::join-team-success
 (fn [{:keys [db]} [_ _]]
   {:db (-> db
            (assoc-in [:failure :join-team] false)
            (assoc-in [:loading :join-team] false))
    :fx [[:show-toast ["success" "Pomyślnie dołączono do zespołu"]]
         [:navigate [:team :team-handle (get-in db [:entities :link-info :team-handle])]]]}))


(re-frame/reg-event-fx
 ::join-team-failure
 (fn [{:keys [db]} [_ result]]
   (let [response-code (get-in result [:status])
         foo (if (= response-code 400) [:show-toast ["error" (get-in result [:response :ls-validation])]] [])
         validation-or-failure (fn [db]
                                 (cond
                                   (= 404 response-code) (assoc-in db [:failure :join-team] true) ; TODO should be not found right?
                                   (or (= 0 response-code) (= 5 (/ response-code 100))) (assoc-in db [:failure :join-team] true)
                                   :else db))]
     {:db (-> db
              (validation-or-failure)
              (assoc-in [:loading :join-team] false))
      :fx [foo]})))
