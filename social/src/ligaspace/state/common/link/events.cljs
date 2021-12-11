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