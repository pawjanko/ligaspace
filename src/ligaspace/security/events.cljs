(ns ligaspace.security.events 
  (:require [re-frame.core :as re-frame]))


(re-frame/reg-event-fx
 ::set-user-info
 (fn [{:keys [db]} [_ user-info]]
   {:db (assoc db :user-info user-info)}))