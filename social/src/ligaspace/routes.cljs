(ns ligaspace.routes
  (:require
   [bidi.bidi :as bidi]
   [pushy.core :as pushy]
   [re-frame.core :as re-frame]
   [ligaspace.state.common.navigation.events :as nav-events]))


(def routes
  (atom
   ["/" {"leagues" :leagues
         "teams" {"" :teams
                  "/new" :new-team
                  ["/" :team-handle] :team}
         "links" {["/" :hash] :link}
         "profile" :profile
         "settings" :settings}]))

(defn parse
  [url]
  (bidi/match-route @routes url))

(defn url-for
  [& args]
  (apply bidi/path-for (into [@routes] args)))

(defn dispatch
  [route]
  (let [panel (keyword (str (name (:handler route)) "-panel"))]
    (re-frame/dispatch [::nav-events/set-active-panel panel (:route-params route)])))

(defonce history
  (pushy/pushy dispatch parse))

(defn navigate!
  [handler]
  (pushy/set-token! history (apply url-for handler)))

(defn start!
  []
  (pushy/start! history))

(re-frame/reg-fx
 :navigate
 (fn [path-parts]
   (navigate! path-parts)))
