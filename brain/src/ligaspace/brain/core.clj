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
   [ligaspace.brain.media.images :as media-images]
   [reitit.middleware :as middleware]
   [ligaspace.brain.middleware :refer [wrap-dev-cors wrap-jwt exception-middleware]]
   [ring.middleware.reload :refer [wrap-reload]]
   [ligaspace.brain.teams.teams :as teams]
   [ligaspace.brain.service.links :as links]
   [reitit.coercion.malli :as malli]
   [reitit.ring.coercion :as rrc]
   [ligaspace.brain.teams.validations :as teams-valid]
   [ligaspace.brain.service.validations :as links-valid])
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

    [["/health-check"
      {:get {:handler (constantly (fn [_] {:status 200}))}}]

     ["/teams"
      ["" {:middleware [wrap-jwt]
           :post       {:handler    teams/create-team-handler
                        :parameters teams-valid/create-team-schema}
           :get        {:handler teams/fetch-teams-handler}}]
      ["/:team-handle"
       {:get {:handler    teams/fetch-single-team-handler
              :parameters teams-valid/fetch-single-team-schema}}]

      ;; #_["/:team-handle/join"
      ;;  {:middleware [wrap-jwt]
      ;;   :get {:handler    teams/
      ;;         :parameters teams-valid/fetch-single-team-schema}}]
      ]

     ["/links" {:middleware [wrap-jwt]}
      ["/team-invites/:team-handle"
       {:post {:handler links/generate-team-invite-link
               :parameters links-valid/generate-team-invite-schema}}]
      ["/link-info"
       {:post {:handler links/fetch-link-info
               :parameters links/fetch-link-info-schema}}]
      ["/join-team"
       {:post {:handler links/join-team
               #_:parameters #_links/fetch-link-info-schema}}]]



     ["/users" {:middleware [wrap-jwt]}
      #_["/:user-id/teams" {:get {:handler    teams/fetch-teams-handler
                                  :parameters teams-valid/fetch-teams-schema}}]]
     #_["/profile-picture" {:post       {:handler    media-images/upload-profile-picture
                                         :parameters {:multipart {}}}
                            :middleware [multipart/multipart-middleware]}]]
    {:data {:muuntaja   m/instance
            :middleware [muuntaja/format-middleware
                         exception-middleware
                         rrc/coerce-request-middleware]
            :coercion (reitit.coercion.malli/create
                       (assoc malli/default-options  :error-keys #{:humanized}))}}) ; TODO no all of endpoints should say about validation + humanized should be renamed/removed
   (reitit-ring/routes
    (reitit-ring/create-default-handler))
   {:middleware [#_wrap-reload wrap-dev-cors]}))

(mount/defstate jetty-server
  :start (run-jetty #'app {:port         3000
                           :join?        false
                           :configurator jetty-conf})
  :stop (.stop jetty-server))

(defn -main [& args]
  (mount/start #'ligaspace.brain.db.common/datasource
               #'ligaspace.brain.keycloak_sync/keycloak-sync
               #'ligaspace.brain.core/jetty-server))


#_(mount/stop #'ligaspace.brain.db.common/datasource
              #'ligaspace.brain.keycloak_sync/keycloak-sync
              #'ligaspace.brain.core/jetty-server)
