(ns ligaspace.platform.common.reframe.security
  (:require [re-frame.core :as re-frame]
            [ligaspace.platform.common.security.keycloak :as keycloak]
            [re-frame.core :as rf]))

(re-frame/reg-event-db
 :security/save-kc
 (fn [db [_ kc]]
   (assoc db :kc kc)))

(re-frame/reg-event-db
 :security/set-user-info
 (fn [db [_ user-info]]
   (assoc db :user-info (select-keys user-info [:token :sub :username]))))

(re-frame/reg-sub
 :security/user-info
 (fn [db _]
   (:user-info db)))

(re-frame/reg-sub
 :security/user-logged-in?
 (fn [_]
   [(rf/subscribe [:security/user-info])])
 (fn [[user-info]]
   (not (nil? user-info))))

(re-frame/reg-fx
 :security/run-with-keycloak!
 (fn [[auth-necessary events-to-dispatch]]
   (keycloak/run-with-keycloak auth-necessary events-to-dispatch)))

(re-frame/reg-event-fx
 :security/wrap-events!
 (fn [{:keys [db]} [_ auth-necessary events-to-dispatch]]
   (if (nil? (:user-info db))
     {:fx [[:security/run-with-keycloak! [auth-necessary events-to-dispatch]]]}
     {:fx [[:misc/dispatch-events [events-to-dispatch]]]})))

(re-frame/reg-fx
 :security/logout-user!
 (fn [kc-object]
   (.logout kc-object)))

(re-frame/reg-fx
 :security/login-user!
 (fn [kc-object]
   (.login kc-object)))

(re-frame/reg-event-fx
 :security/login-user
 (fn [{:keys [db]} [_ _]]
   {:fx [[:security/login-user! (:kc db)]]}))

(re-frame/reg-event-fx
 :security/logout-user ; TODO maybe it can be reg-fx
 (fn [{:keys [db]} [_ _]]
   {:fx [[:security/logout-user! (:kc db)]]}))

(re-frame/reg-event-fx
 :security/tick
 (fn [cofx _]
   (keycloak/check-to-update-token (get-in cofx [:db :kc]))
   {}))

(re-frame/reg-event-fx
 :security/token-to-update-save
 (fn [{:keys [db]} [_ token]]
   {:db (assoc-in db [:user-info :token] token)}))
