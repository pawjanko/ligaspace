(ns ligaspace.state.common.security.events
  (:require [re-frame.core :as re-frame]
            [ligaspace.security.keycloak :as kc]))


(re-frame/reg-event-db
 ::save-kc
 (fn [db [_ kc]]
   (assoc db :kc kc)))


(re-frame/reg-event-db
 ::set-user-info
 (fn [db [_ user-info]]
   (assoc db :user-info (select-keys user-info [:token :sub :username]))))


(re-frame/reg-fx
 :kc-wrapper
 (fn [[auth-necessary events-to-dispatch]]
   (kc/kc-wrapper-fn auth-necessary events-to-dispatch)))


(re-frame/reg-fx
 :dispatch-allllll
 (fn [[events-to-dispatch]]
   (doall (map #(re-frame/dispatch %) events-to-dispatch))))


(re-frame/reg-event-fx
 ::kc-wrapper2 ; TODO maybe it can be reg-fx
 (fn [{:keys [db]} [_ auth-necessary events-to-dispatch]]
   (if (nil? (:user-info db))
     {:fx [[:kc-wrapper [auth-necessary events-to-dispatch]]]}
     {:fx [[:dispatch-allllll [events-to-dispatch]]]})))

(re-frame/reg-event-fx
 ::logout-user ; TODO maybe it can be reg-fx
 (fn [{:keys [db]} [_ _]]
   (.logout (:kc db))
   {:db (dissoc db :kc :user-info)}))


(re-frame/reg-event-fx
 ::login-user ; TODO maybe it can be reg-fx
 (fn [{:keys [db]} [_ _]]
   (.login (:kc db))))

(re-frame/reg-event-fx
 ::register-user ; TODO maybe it can be reg-fx
 (fn [{:keys [db]} [_ _]]
   (.register (:kc db))))

(re-frame/reg-event-fx
 :token-to-update/tick ; TODO check if it can be :: instead of :
 (fn [cofx _]
   (kc/check-to-update-token (get-in cofx [:db :kc]))
   {}))

(re-frame/reg-event-fx
 ::token-to-update-save
 (fn [{:keys [db]} [_ token]]
   {:db (assoc-in db [:user-info :token] token)}))
