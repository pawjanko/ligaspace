(ns ligaspace.panels.settings
  (:require
   [ligaspace.panels.common :refer [panels]]
   [ligaspace.components.common :refer [top-bar-wrapper title-container-wrapper]]))


(defn settings-panel []
  [top-bar-wrapper
   [:div
    [:h1 "Settings"]]])
(defmethod panels :settings-panel [] [settings-panel])