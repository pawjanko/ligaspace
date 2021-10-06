(ns ligaspace.brain.core
  (:gen-class)
  (:require
   [reitit.ring :as reitit-ring]
   [ring.adapter.jetty :refer [run-jetty]]
   [muuntaja.core :as m]
   [reitit.ring.middleware.muuntaja :as muuntaja]
   [ligaspace.brain.keycloak_sync]
   [ligaspace.brain.db.common]
   [mount.core :as mount]
   [reitit.ring.middleware.multipart :as multipart]
   [taoensso.timbre :as timbre :refer [info]]
   [ligaspace.brain.media.images :as media-images]
   [ring.middleware.reload :refer [wrap-reload]]
   [ring.middleware.cors :refer [wrap-cors]]
   [ring.middleware.jwt :as jwt])
  (:import [org.eclipse.jetty.server.handler StatisticsHandler]))


(defn index-handler
  [_request]
  (info _request)
  {:status 200
   :body   {:foo "foo"
            :bar 2}})


(defn jetty-conf
  [server]
  (let [stats-handler (StatisticsHandler.)
        default-handler (.getHandler server)]
    (.setHandler stats-handler default-handler)
    (.setHandler server stats-handler)
    (.setStopTimeout  server 60000)
    (.setStopAtShutdown server true)))

(def app
  (reitit-ring/ring-handler
   (reitit-ring/router
    [["/teams" {:get {:handler index-handler}}]
     ["/profile-picture" {:post       {:handler    media-images/upload-profile-picture
                                       :parameters {:multipart {}}}
                          :middleware [multipart/multipart-middleware]}]]
    {:data {:muuntaja   m/instance
            :middleware [muuntaja/format-middleware]}})
   (reitit-ring/routes
    (reitit-ring/create-default-handler))
   {:middleware [wrap-reload
                 #(wrap-cors %
                             :access-control-allow-origin [#".*"] ; TODO change this
                             :access-control-allow-methods [:get :post])
                 #(jwt/wrap-jwt % {:reject-missing-token? true
                                   :issuers               {"http://127.0.0.1:8080/auth/realms/LIGASPACE"
                                                           {:alg :RS256
                                                            :jwk-endpoint "http://127.0.0.1:8080/auth/realms/LIGASPACE/protocol/openid-connect/certs"}}})]}))

(mount/defstate jetty-server
  :start (run-jetty #'app {:port         3000
                           :join?        false
                           :configurator jetty-conf})
  :stop (.stop jetty-server))

(defn -main [& args]
  (mount/start #'ligaspace.brain.db.common/datasource
               #'ligaspace.brain.keycloak_sync/keycloak-sync
               #'ligaspace.brain.core/jetty-server))

