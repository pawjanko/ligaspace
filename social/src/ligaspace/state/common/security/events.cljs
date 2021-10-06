(ns ligaspace.state.common.security.events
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
   (if (nil? (:user-info db))
     {:db (assoc db :kc (kc/init-and-authenticate config/keycloak-config))}
     {:db db})))

(re-frame/reg-event-fx
 ::logout-user ; TODO maybe it can be reg-fx
 (fn [{:keys [db]} [_ _]]
   (.logout (:kc db))
   {:db (assoc db :kc nil)}))

(re-frame/reg-event-fx
 :token-to-update/tick ; TODO check if it can be :: instead of :
 (fn [cofx _]
   (kc/check-to-update-token (get-in cofx [:db :kc]))
   {}))

(re-frame/reg-event-fx
 ::token-to-update-save
 (fn [{:keys [db]} [_ token]]
   {:db (assoc-in db [:user-info :token] token)}))
