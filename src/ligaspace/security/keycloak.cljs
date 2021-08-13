(ns ligaspace.security.keycloak
  (:require
   [re-frame.core :as re-frame]
   [taoensso.timbre :as timbre :refer-macros [debug info error]]
   [ligaspace.security.tokentimer :as interval] ; TODO interval wtf?
   [ligaspace.config :as config]
   ["keycloak-js" :as keycloak-js]))

; TODO cleanup here a little bit
(defn- start-token-refresher []
  ;; event triggered every 30s to check for the keycloak token to be updated
  (interval/register-interval-handlers :ligaspace.security.events/token-to-update nil 30000)
  (re-frame/dispatch [:token-to-update/start])) ; TODO is this dispatch necesarry?

(defn init-and-authenticate
  [keycloak-config]
  (debug "load keycloak with config " keycloak-config)
  (let [js-keycloak-config (clj->js keycloak-config)
        ;;Create the javascript Keycloak object giving it the configuration
        keycloak-obj (keycloak-js js-keycloak-config)]
    (-> keycloak-obj
        ;; If the init is correct and the user is not authenticated, the Keycloak will redirect the browser to the Keycloak server login screen for her to be authenticated and then redirect back a second time here properly authenticated.
        (.init #js {"onLoad" "login-required"
                    "checkLoginIframe" false})
        (.success (fn [authenticated]
                    (info "login succeeded?" authenticated)
                    ;; Else if the init is correct and at that point the user is authenticated, we provide a lambda that is called back calling the "loadUserInfo" function against the keycloak server 
                    (when authenticated
                      (-> keycloak-obj
                          (.loadUserInfo)
                          (.success (fn [user-info]
                                      (when config/debug?
                                        (info "User token is " (.-token keycloak-obj)))
                                      ;; if we succeed to load the user info we dispatch a re-frame event to store the user info in DB
                                      ;; and store the token in a "X-Authorization-Token" cookie
                                      (re-frame/dispatch [:ligaspace.security.events/set-user-info
                                                          (merge {:token (.-token keycloak-obj)}
                                                                 (js->clj user-info :keywordize-keys true))])))))))
        (.error (fn [] (error "Failed to initialize Keycloak"))))
    ;; The token is short lived so we must refresh it regularly, here we start the refresher "background" process thanks to core.async
    (start-token-refresher)
    ;; Then we return the stateful Keycloak object that will represent the "state" of the security stuff in our app (see the defstate :start fn below)
    keycloak-obj))




(defn check-to-update-token
  [kc-object]
  (let [kc kc-object]
    (-> kc
        (.updateToken 180);refresh token every 180 seconds / 3mn
        (.success (fn [refreshed]                    
                    (when refreshed                    
                      (re-frame/dispatch [:ligaspace.security.events/token-to-update-save  (.-token kc)]))))
        (.error (fn [] (.logout kc))))))
