(ns ligaspace.state.common.teams.events
  (:require [re-frame.core :as re-frame]
            [ajax.json :as json]))


(re-frame/reg-event-fx
 ::fetch-teams
 (fn [{:keys [db]} [_ _]]
   {:http-xhrio {:method          :get
                 :uri             "http://localhost:3000/foo"  ;; evaluates to "api/articles/"
                    ;;  :params          params                 ;; include params in the request
                ;;  :headers         (auth-header db)       ;; get and pass user token obtained during login
                 :response-format (json/json-response-format {:keywords? true}) ;; json response and all keys to keywords
                 :on-success      [::fetch-teams-success] ;; trigger get-articles-success event
                 :on-failure      [::fetch-teams-failure]} ;; trigger api-request-error with :get-articles
    }))


(re-frame/reg-event-db
 ::fetch-teams-success
 (fn [db [_ result]]
   (assoc db :success-http-result result)))


(re-frame/reg-event-db
 ::fetch-teams-failure
 (fn [db [_ result]]
    ;; result is a map containing details of the failure
   (assoc db :failure-http-result result)))
