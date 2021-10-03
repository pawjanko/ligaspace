(ns ligaspace.state.common.navigation.events
  (:require
   [re-frame.core :as re-frame]
   [ligaspace.state.common.db :as db]
   [ligaspace.state.common.security.events :as security-events]))


(re-frame/reg-event-fx
 ::navigate
 (fn [_ [_ handler]]
   {:navigate handler}))

(re-frame/reg-event-fx
 ::set-active-panel
 (fn [{:keys [db]} [_ active-panel]]
   (let [effects {:db (assoc db :active-panel active-panel)}]
     (case active-panel
       :default-panel effects
       (if (nil? (:user-info db))
         (assoc effects :fx [[:dispatch [::security-events/authenticate-user]]])
         effects)))))