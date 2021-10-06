(ns ligaspace.core
  (:require
   [reagent.dom :as rdom]
   [re-frame.core :as re-frame]
   [ligaspace.state.common.events :as init-events]
   [ligaspace.state.common.navigation.events]   
   [ligaspace.routes :as routes]
   [ligaspace.panels.main :refer [main-panel]]
   [ligaspace.config :as config]
   [day8.re-frame.http-fx]
   [ligaspace.state.common.security.events :as security-events]))


(defn dev-setup []
  (when config/debug?
    (println "dev mode")))

(defn ^:dev/after-load mount-root []
  (re-frame/clear-subscription-cache!)
  (let [root-el (.getElementById js/document "app")]
    (rdom/unmount-component-at-node root-el)
    (rdom/render [main-panel] root-el)))

(defn init []
  (routes/start!)
  (re-frame/dispatch-sync [::init-events/initialize-db])
  (dev-setup)
  (mount-root))
