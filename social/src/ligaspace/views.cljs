(ns ligaspace.views
  (:use
   [jayq.core :only [$]])
  (:require
   [re-frame.core :as re-frame]
   [reagent.core :as reagent]
   [ligaspace.events :as events]
   [ligaspace.routes :as routes]
   [ligaspace.subs :as subs]
   [ligaspace.components.top-bar :refer [top-bar]]))


(defn panel-template
  [panel]
  (reagent/create-class
   {:component-did-mount
    (fn [] (.sticky ($ :.ui.sticky) (clj->js {:context "#context"})))
    :reagent-render
    (fn []
      [:div
       [:div.ui.sticky
        [top-bar]]
       [:div#context {:style {:margin-top 100}}
        [panel]]])}))

(defn teams-panel []
  [panel-template
   (fn []
     [:div
      [:h1 "TEAMS"]
      [:h1 "TEAMS"]
      [:h1 "TEAMS"]])])
(defmethod routes/panels :teams-panel [] [teams-panel])


(defn profile-panel []
  [panel-template
   (fn []
     [:div
      [:h1 "Profile"]
      [:h1 "Profile"]
      [:h1 "Profile"]])])
(defmethod routes/panels :profile-panel [] [profile-panel])


(defn settings-panel []
  [panel-template
   (fn []
     [:div
      [:h1 "Settings"]
      
      [:h1 "Settings"]
      [:h1 "Settings"]
      [:span [:h1 "Settings"] [:h1 "Settings"]]
      [:img.ui.massive.image {:src "http://127.0.0.1:5000/static/LIGASPACE.svg"}]
      [:h1 "Settings"]
      [:h1 "Settings"]
      [:h1 "Settings"]
      [:h1 "Settings"]
      [:h1 "Settings"]
      [:h1 "Settings"]
      [:h1 "Settings"]
      [:h1 "Settings"]])])
(defmethod routes/panels :settings-panel [] [settings-panel])


(defn leagues-panel []
  [panel-template
   (fn []
     [:div
      [:h1 "LEAGUES"]
      [:p "A route is formed as a pair: [ <pattern> <matched> ]

The left-hand-side of a pair is the pattern. It can match a path, either fully or partially. The simplest pattern is a string, but other types of patterns are also possible, including segmented paths, regular expressions, records, in various combinations.

The right-hand-side indicates the result of the match (in the case that the pattern is matched fully) or a route sub-structure that attempts to match on the remainder of the path (in the case that the pattern is matched partially). The route structure is a recursive structure.

This BNF grammar formally defines the basic route structure, although it is possible extend these definitions by adding types that satisfy the protocols used in bidi (more on this later)."]])])
(defmethod routes/panels :leagues-panel [] [leagues-panel])

(defn main-panel []
  (let [active-panel (re-frame/subscribe [::subs/active-panel])]
    (routes/panels @active-panel)))
