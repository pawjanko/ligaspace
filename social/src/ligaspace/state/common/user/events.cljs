(ns ligaspace.state.common.user.events
  (:require [ligaspace.state.common.utils :refer [xhr-default]]
            [re-frame.core :as re-frame]))


(re-frame/reg-event-fx
 ::fetch-user
 (fn [{:keys [db]} [_ username]]
   {:http-xhrio (xhr-default db
                             {:method          :get
                              :suffix-uri (str "users/" username)
                              :on-success      [::fetch-user-success]
                              :on-failure      [::fetch-user-failure]})
    :db (-> db
            (assoc-in [:entities :user-profile] nil)
            (assoc-in [:failure :fetch-user] false)
            (assoc-in [:not-found :fetch-user] false)
            (assoc-in [:loading :fetch-user] true))}))


(re-frame/reg-event-db
 ::fetch-user-success
 (fn [db [_ result]]
   (-> db
       (assoc-in [:entities :user-profile] result)
       (assoc-in [:failure :fetch-user] false)
       (assoc-in [:not-found :fetch-user] false)
       (assoc-in [:loading :fetch-user] false))))


(re-frame/reg-event-db
 ::fetch-user-failure
 (fn [db [_ result]]
   (let [response-code (get-in result [:status])
         not-found-or-failure (fn [db]
                                (if (= 404 response-code)
                                  (assoc-in db [:not-found :fetch-user] true)
                                  (assoc-in db [:failure :fetch-user] true)))]
     (-> db
         (not-found-or-failure)
         (assoc-in [:loading :fetch-user] false)))))

