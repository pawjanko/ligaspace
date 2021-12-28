(ns ligaspace.security.keycloak
  (:require
   [re-frame.core :as re-frame]
   [taoensso.timbre :as timbre :refer-macros [debug info error]]
   [ligaspace.security.tokentimer :as tokentimer] ; TODO interval wtf?
   [ligaspace.config :as config]
  ;;  [ligaspace.state.common.security.events :as security-events]
   ["keycloak-js" :as keycloak-js]))

; TODO cleanup here a little bit
(defn- start-token-refresher []
  ;; event triggered every 30s to check for the keycloak token to be updated
  (tokentimer/register-interval-handlers :ligaspace.security.events/token-to-update nil config/refresh-token-tick-freq)
  (re-frame/dispatch [:token-to-update/start])) ; TODO is this dispatch necesarry?

(defn init-and-authenticate
  [keycloak-config  events-to-dispatch]
  (debug "load keycloak with config " keycloak-config)
  (let [js-keycloak-config (clj->js keycloak-config)
        keycloak-obj (keycloak-js js-keycloak-config)]
    (-> keycloak-obj
        (.init #js {"onLoad"           "login-required"
                    "checkLoginIframe" false})
        (.success (fn [authenticated]
                    (when authenticated
                      (-> keycloak-obj
                          (.loadUserInfo)
                          (.success (fn [user-info]
                                      (when config/debug?
                                        (info "User token is " (.-token keycloak-obj)))
                                      (re-frame/dispatch [:ligaspace.state.common.security.events/set-user-info
                                                          (merge {:token (.-token keycloak-obj)}
                                                                 (js->clj user-info :keywordize-keys true))])
                                      (doall (map #(re-frame/dispatch %) events-to-dispatch))))))))
        (.error (fn []
                  (error "Failed to initialize Keycloak")))) ; TODO should be redirect to Keycloak
    (start-token-refresher)
    keycloak-obj))


(defn kc-wrapper-fn
  [auth-necessary events-to-dispatch]
  (println events-to-dispatch)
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
                                          (when config/debug?
                                            (info "User token is " (.-token keycloak-obj)))
                                          (re-frame/dispatch [:ligaspace.state.common.security.events/set-user-info
                                                              (merge {:token (.-token keycloak-obj)}
                                                                     (js->clj user-info :keywordize-keys true))])
                                          (doall (map #(re-frame/dispatch %) events-to-dispatch)))))
                          (start-token-refresher))
                      (do (when auth-necessary
                            (.login keycloak-obj))
                          (doall (map #(re-frame/dispatch %) events-to-dispatch))))))
        (.error (fn []
                  (error "Failed to initialize Keycloak")))) ; TODO should be redirect to Keycloak
    (re-frame/dispatch [:ligaspace.state.common.security.events/save-kc keycloak-obj])
    keycloak-obj))


(defn check-to-update-token
  [kc-object]
  (let [kc kc-object]
    (-> kc
        (.updateToken 180)
        (.success (fn [refreshed]
                    (when refreshed
                      (re-frame/dispatch [:ligaspace.state.common.security.events/token-to-update-save  (.-token kc)]))))
        (.error (fn [] (.logout kc))))))
