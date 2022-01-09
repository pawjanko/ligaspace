(ns ligaspace.platform.core
  (:require
   [reagent.dom :as rdom]
   [re-frame.core :as re-frame]   
   [ligaspace.platform.routes :as routes]   
   [ligaspace.platform.config :as config]
   [ligaspace.platform.db :as db]   
   [ligaspace.platform.panel.main :refer [main-panel]]))


(re-frame/reg-event-db
 :core/init-page
 (fn [_ _]
   db/default-db))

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
  (re-frame/dispatch-sync [:core/init-page])
  (dev-setup)
  (mount-root))
