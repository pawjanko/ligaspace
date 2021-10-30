(ns ligaspace.state.common.teams.events
  (:require [re-frame.core :as re-frame]
            [ligaspace.state.common.utils :refer [xhr-default]]
            [fork.re-frame :as fork]
            #_[ligaspace.state.common.navigation.events :as nav-events]))


(re-frame/reg-event-fx
 ::fetch-teams
 (fn [{:keys [db]} [_ _]]
   {:http-xhrio (xhr-default db
                             {:method          :get
                              :suffix-uri      (str "users/" (-> db (:user-info) (:sub)) "/teams")
                              :on-success      [::fetch-teams-success]
                              :on-failure      [::fetch-teams-failure]})
    :db (-> db
            (assoc-in [:entities :teams] [])
            (assoc-in [:failure :teams-panel] false)
            (assoc-in [:loading :teams-panel] true))}))


(re-frame/reg-event-db
 ::fetch-teams-success
 (fn [db [_ result]]
   (-> db
       (assoc-in [:entities :teams] result)
       (assoc-in [:failure :teams-panel] false)
       (assoc-in [:loading :teams-panel] false))))


(re-frame/reg-event-db
 ::fetch-teams-failure
 (fn [db [_ _]]
   (-> db
       (assoc-in [:failure :teams-panel] true)
       (assoc-in [:loading :teams-panel] false))))




(re-frame/reg-event-fx
 ::create-team
 (fn [{db :db} [_ {:keys [values path]}]]
   {:db (fork/set-submitting db path true)
    :http-xhrio (xhr-default db
                             {:method          :post
                              :suffix-uri      "teams"
                              :params values
                              :on-success      [::create-team-success path]
                              :on-failure      [::create-team-failure path]})}))


(re-frame/reg-event-fx
 ::create-team-success
 (fn [{db :db} [_ path result]]
   {:db (-> db
            (fork/set-submitting path false)
            (fork/set-server-message path "FOFODJLFDLSKJLKSDJF"))
    :fx [[:navigate :teams]]}))





(re-frame/reg-event-fx
 ::create-team-failure
 (fn [{db :db} [_ path result]]
   {:db (-> db
            (fork/set-submitting path false)
            (fork/set-server-message path (get-in result [:response :humanized])))})) ; TODO not always such response? What if server is down?



(re-frame/reg-event-fx
 ::remove-input-error-msg
 (fn [{db :db} [_ path input-name]]
   {:db (-> db
            (update-in (conj path :server-message) dissoc input-name))}))




