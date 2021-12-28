(ns ligaspace.state.common.navigation.events
  (:require
   [re-frame.core :as re-frame]
   [ligaspace.state.common.security.events :as security-events]
   [ligaspace.state.common.teams.events :as teams-events]
   [ligaspace.state.common.link.events :as links-events]
   [ligaspace.state.common.user.events :as users-events]))


(re-frame/reg-event-fx
 ::navigate
 (fn [_ [_ path-parts]]
   {:navigate path-parts}))


(re-frame/reg-event-fx
 ::set-active-panel
 (fn [{:keys [db]} [_ active-panel route-params]]
   (let [effects {:db (assoc db :active-panel active-panel)}]
     (case active-panel
       :teams-panel (assoc effects
                           :fx [[:dispatch [::security-events/kc-wrapper2
                                            true
                                            [[::teams-events/fetch-teams]]]]])
       :new-team-panel (assoc effects
                              :fx [[:dispatch [::security-events/kc-wrapper2
                                               true
                                               []]]])
       :team-panel (assoc effects
                          :fx [[:dispatch [::security-events/kc-wrapper2
                                           false
                                           [[::teams-events/set-team-panel-team (:team-handle route-params)]
                                            [::teams-events/fetch-single-team (:team-handle route-params)]]]]])
       :user-panel (assoc effects
                          :fx [[:dispatch [::security-events/kc-wrapper2
                                           false
                                           [[::users-events/fetch-user (:username route-params)]]]]])
       :link-panel (assoc effects

                          :fx [[:dispatch [::security-events/kc-wrapper2
                                           true
                                           [[::security-events/authenticated-dispatch [[::links-events/fetch-link-info (:hash route-params)]]]]]]])
       effects))))
