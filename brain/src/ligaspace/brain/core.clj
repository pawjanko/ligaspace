(ns ligaspace.brain.core
  (:require [ligaspace.brain.middleware :refer [middleware]]
            [reitit.ring :as reitit-ring]
            [ring.adapter.jetty :refer [run-jetty]]))


(defn index-handler
  [_request]
  {:status 200
   :headers {"Content-Type" "text/html"}
   :body "foo"})

(def app
  (reitit-ring/ring-handler
   (reitit-ring/router
    [["/foo" {:get {:handler index-handler}}]])
   (reitit-ring/routes
    (reitit-ring/create-resource-handler {:path "/" :root "/public"})
    (reitit-ring/create-default-handler))
   {:middleware middleware}))


(defn -main [& args]
  (let [port 3000]
    (run-jetty #'app {:port port :join? false})))

