(ns ligaspace.state.common.navigation.events
  (:require
   [re-frame.core :as re-frame]
   [ligaspace.state.common.security.events :as security-events]
   [ligaspace.state.common.teams.events :as teams-events]))




(re-frame/reg-event-fx
 ::navigate
 (fn [_ [_ handler]]
   {:navigate handler}))

(re-frame/reg-event-fx
 ::set-active-panel
 (fn [{:keys [db]} [_ active-panel]]
   (let [effects {:db (assoc db :active-panel active-panel)
                  :fx [[:dispatch [::security-events/authenticate-user]]]}]
     (case active-panel
       :teams-panel (update-in effects [:fx] conj [:dispatch [::teams-events/fetch-teams]])
       effects))))




