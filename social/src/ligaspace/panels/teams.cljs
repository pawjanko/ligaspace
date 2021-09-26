(ns ligaspace.panels.teams
  (:require
   [ligaspace.panels.common :refer [panel-template panels]]))


(defn teams-panel []
  [panel-template
   (fn []
     [:div
      [:h1 "TEAMS"]
      [:h1 "TEAMS"]
      [:h1 "TEAMS"]])])
(defmethod panels :teams-panel [] [teams-panel])