(ns ligaspace.panels.not-found
  (:require
   [ligaspace.panels.common :refer [panels]]
   [ligaspace.components.common :refer [top-bar-wrapper]]))


(defn not-found-panel
  []
  [top-bar-wrapper
   [:div
    [:h1 "NOT FOUND"]]])
(defmethod panels :default [] [not-found-panel])