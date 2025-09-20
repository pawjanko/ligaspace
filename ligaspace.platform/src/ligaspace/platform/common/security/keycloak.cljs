(ns ligaspace.platform.common.security.keycloak
  (:require [cljs.core.async :refer [put!]]
            [ligaspace.platform.config :as config]
            [ligaspace.platform.common.security.interval :refer [interval]]
            [re-frame.core :as re-frame]
            [taoensso.timbre :refer [error]]
            ["keycloak-js" :as keycloak-js]))


(defn register-interval-handlers
  [event-prefix timeout-in-msecs]
  (let [prefix (name event-prefix)
        control-channel (interval timeout-in-msecs
                                  re-frame/dispatch [(keyword prefix "tick")])]
    (doseq [action [:start :stop :restart :exit]]
      (re-frame/reg-event-db
       (keyword prefix (name action))
       (fn [db _]
         (put! control-channel action)
         db)))))

(defn- start-token-refresher
  []
  (register-interval-handlers :security config/refresh-token-tick-freq)
  (re-frame/dispatch [:security/start])) ; TODO is this dispatch necesarry?


(defn run-with-keycloak!
  [auth-necessary events-to-dispatch]
  (let [js-keycloak-config (clj->js config/keycloak-config)
        keycloak-obj (keycloak-js js-keycloak-config)]
    (-> keycloak-obj
        (.init #js {"onLoad"           "check-sso"
                    "checkLoginIframe" false})
        (.success (fn [authenticated]
                    (if authenticated
                      (do (-> keycloak-obj
                              (.loadUserInfo)
                              (.success (fn [user-info]
                                          (re-frame/dispatch [:security/set-user-info
                                                              (merge {:token (.-token keycloak-obj)}
                                                                     (js->clj user-info :keywordize-keys true))])
                                          (doall (map #(re-frame/dispatch %) events-to-dispatch)))))
                          (start-token-refresher))
                      (do (when auth-necessary
                            (.login keycloak-obj))
                          (doall (map #(re-frame/dispatch %) events-to-dispatch))))))
        (.error (fn []
                  (error "We have a problem please contact: support@ligaspace.com"))))
    (re-frame/dispatch [:security/save-kc keycloak-obj])
    keycloak-obj))


(defn check-to-update-token
  [kc-object]
  (let [kc kc-object]
    (-> kc
        (.updateToken 180)
        (.success (fn [refreshed]
                    (when refreshed
                      (re-frame/dispatch [:security/token-to-update-save  (.-token kc)]))))
        (.error (fn [] (.logout kc))))))
