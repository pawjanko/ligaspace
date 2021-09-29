(ns ligaspace.panels.settings
  (:require
   [ligaspace.panels.common :refer [panel-template panels]]))


(defn settings-panel []
  [panel-template
   (fn []
     [:div
      [:h1 "Settings"]])])
(defmethod panels :settings-panel [] [settings-panel])