(ns ligaspace.events
  (:require
   [re-frame.core :as re-frame]
   [ligaspace.db :as db]
   ))

(re-frame/reg-event-db
 ::initialize-db
 (fn [_ _]
   db/default-db))

(re-frame/reg-event-fx
  ::navigate
  (fn [_ [_ handler]]
   {:navigate handler}))

(re-frame/reg-event-fx
 ::set-active-panel
 (fn [{:keys [db]} [_ active-panel]]
   {:db (assoc db :active-panel active-panel)}))


(re-frame/reg-event-fx
 ::set-user-info
 [(re-frame/inject-cofx :cookie)]
 (fn [{:keys [db]} [_ user-info]]
   {:cookie {"X-Authorization-Token" (:token user-info)}
    :db (assoc db :user-info user-info)}))
