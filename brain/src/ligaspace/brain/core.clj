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
   [ligaspace.brain.middleware :refer [wrap-dev-cors wrap-jwt exception-middleware]])
  (:import [org.eclipse.jetty.server.handler StatisticsHandler]))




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
    [["/health-check" {:get {:handler (fn [_] {:status 200})}}]
     ["/users" {:middleware [wrap-jwt]}
      ["/:user-id/teams" {:get {:handler teams/fetch-teams-handler}}]]
     ["/profile-picture" {:post       {:handler    media-images/upload-profile-picture
                                       :parameters {:multipart {}}}
                          :middleware [multipart/multipart-middleware]}]]
    {:data {:muuntaja   m/instance
            :middleware [muuntaja/format-middleware exception-middleware]}})
   (reitit-ring/routes
    (reitit-ring/create-default-handler))
   {:middleware [wrap-dev-cors]}))

(mount/defstate jetty-server
  :start (run-jetty #'app {:port         3000
                           :join?        false
                           :configurator jetty-conf})
  :stop (.stop jetty-server))

(defn -main [& args]
  (mount/start #'ligaspace.brain.db.common/datasource
               #'ligaspace.brain.keycloak_sync/keycloak-sync
               #'ligaspace.brain.core/jetty-server))

