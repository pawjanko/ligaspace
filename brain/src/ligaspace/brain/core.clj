(ns ligaspace.brain.core
  (:require [ligaspace.brain.middleware :refer [middleware]]
            [reitit.ring :as reitit-ring]
            [ring.adapter.jetty :refer [run-jetty]]
            [muuntaja.core :as m]
            [reitit.ring.middleware.muuntaja :as muuntaja]
            [ligaspace.brain.keycloaksync :refer [keycloak-sync]]
            [mount.core :as mount]))


(defn index-handler
  [_request]
  {:status 200
   :body {:foo "foo"
          :bar 2}})



(def app
  (reitit-ring/ring-handler
   (reitit-ring/router
    [["/foo" {:get {:handler index-handler}}]]
    {:data {:muuntaja m/instance
            :middleware [muuntaja/format-middleware]}})
   (reitit-ring/routes
    (reitit-ring/create-resource-handler {:path "/" :root "/public"})
    (reitit-ring/create-default-handler))
   {:middleware middleware})) ; TODO change to middleware per env

(defn -main [& args]
  (let [port 3000]
    (run-jetty #'app {:port port :join? false}))
  (mount/start))
