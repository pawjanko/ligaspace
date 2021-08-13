(ns ligaspace.events
  (:require
   [re-frame.core :as re-frame]
   [ligaspace.db :as db]))


(re-frame/reg-event-fx
 ::initialize-db
 (fn [_ [_ _]]
   {:db db/default-db
    :fx [[:dispatch [:ligaspace.security.events/authenticate-user]]]}))


(re-frame/reg-event-fx
 ::navigate
 (fn [_ [_ handler]]
   {:navigate handler}))

(re-frame/reg-event-fx
 ::set-active-panel
 (fn [{:keys [db]} [_ active-panel]]
   {:db (assoc db :active-panel active-panel)}))
