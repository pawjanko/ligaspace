(ns ligaspace.state.common.teams.events
  (:require [re-frame.core :as re-frame]
            [ajax.json :as json]))


(defn- auth-header
  [db]
  {:Authorization (str "Bearer " (-> db
                                     (:user-info)
                                     (:token)))})






(re-frame/reg-event-fx
 ::fetch-teams
 (fn [{:keys [db]} [_ _]]
   {:http-xhrio {:method          :get
                 :uri             (str "http://localhost:3000/users/" (-> db (:user-info) (:sub)) "/teams")
                 :headers         (auth-header db)
                 :response-format (json/json-response-format {:keywords? true})
                 :on-success      [::fetch-teams-success]
                 :on-failure      [::fetch-teams-failure]
                 :timeout 10000}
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
