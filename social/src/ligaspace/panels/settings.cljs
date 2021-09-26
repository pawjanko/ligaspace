(ns ligaspace.panels.settings
  (:require
   [ligaspace.panels.common :refer [panel-template panels]]))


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
(defmethod panels :settings-panel [] [settings-panel])