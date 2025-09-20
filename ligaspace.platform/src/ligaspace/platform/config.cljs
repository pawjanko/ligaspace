(ns ligaspace.platform.config)

(def debug?
  ^boolean goog.DEBUG)

(def brain-url "http://localhost:3000/")

(def keycloak-config
  (let [common-config {:clientId "ligaspace"
                       :realm "LIGASPACE"
                       :public-client true}]
    (if debug?
      (assoc common-config :url "http://127.0.0.1:8080/auth/")
      (assoc common-config :url "https://auth.ligaspace.com/"))))

(def refresh-token-tick-freq 30000)
