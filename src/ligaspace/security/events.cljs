(ns ligaspace.security.events
  (:require [re-frame.core :as re-frame]
            [ligaspace.security.keycloak :as kc]
            [ligaspace.config :as config]))


(re-frame/reg-event-fx ; TODO change to reg-event-db
 ::set-user-info
 (fn [{:keys [db]} [_ user-info]]
   {:db (assoc db :user-info (select-keys user-info [:token :sub]))}))


(re-frame/reg-event-fx
 ::authenticate-user ; TODO maybe it can be reg-fx
 (fn [{:keys [db]} [_ _]]
   {:db (assoc db :kc (kc/init-and-authenticate config/keycloak-config))}))

(re-frame/reg-event-fx
 ::logout-user ; TODO maybe it can be reg-fx
 (fn [{:keys [db]} [_ _]]
   (.logout (:kc db))
   {:db (assoc db :kc nil)}))
