(ns ligaspace.platform.routes
  (:require
   [bidi.bidi :as bidi]
   [pushy.core :as pushy]
   [re-frame.core :as re-frame]))

(defmulti panels identity)
(defmethod panels :default [] [:div "No panel found for this route."])

(def routes
  (atom
   ["/" {"default/" {"table" :table
                    "add-scores" :add-scores}}]))

(defn parse
  [url]
  (bidi/match-route @routes url))

(defn url-for
  [& args]
  (apply bidi/path-for (into [@routes] args)))

(defn dispatch
  [route]
  (let [panel (keyword (name (:handler route)))]
    (re-frame/dispatch [:router/set-active-panel panel])))

(defonce history
  (pushy/pushy dispatch parse))

(defn navigate!
  [handler]
  (pushy/set-token! history (url-for handler)))

(defn start!
  []
  (pushy/start! history))

(defn set-router-effects
  ([db active-panel]
   {:db (assoc db :active-panel active-panel)})
  ([db active-panel auth-necessary events-to-dispatch]
   {:db (assoc db :active-panel active-panel)
    :fx [[:dispatch [:security/wrap-events! auth-necessary events-to-dispatch]]]}))
