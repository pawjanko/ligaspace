(ns ligaspace.state.common.security.events
  (:require [re-frame.core :as re-frame]
            [ligaspace.security.keycloak :as kc]
            [ligaspace.config :as config]))


(re-frame/reg-event-db
 ::save-kc
 (fn [db [_ kc]]
   (assoc db :kc kc)))


(re-frame/reg-fx
 :authenticate-then-dispatch-fx
 (fn [event-to-dispatch]
   (re-frame/dispatch [::save-kc (kc/init-and-authenticate config/keycloak-config event-to-dispatch)])))


(re-frame/reg-event-db
 ::set-user-info
 (fn [db [_ user-info]]
   (assoc db :user-info (select-keys user-info [:token :sub]))))

(re-frame/reg-event-fx
 ::authenticated-dispatch
(fn [{:keys [db]} [_ event-to-dispatch]]
   (if (nil? (:user-info db))
     {:db db
      :authenticate-then-dispatch-fx event-to-dispatch}
     {:db db
      :fx [[:dispatch [event-to-dispatch]]]})))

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
