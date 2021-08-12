(ns ligaspace.security.events
  (:require [re-frame.core :as re-frame]
            [ligaspace.security.keycloak :as kc]))


(re-frame/reg-event-fx ; TODO change to reg-event-db
 ::set-user-info
 (fn [{:keys [db]} [_ user-info]]
   {:db (assoc db :user-info user-info)}))


(re-frame/reg-event-fx
 ::authenticate-user ; TODO maybe it can be reg-fx
 (fn [_ _]
   (kc/init-and-authenticate {:url "http://127.0.0.1:8080/auth/"
                              :clientId "lsapp"
                              :realm "ligaspace"
                              :public-client true})
   {}))
