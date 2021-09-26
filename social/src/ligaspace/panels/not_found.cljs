(ns ligaspace.panels.not-found
  (:require
   [ligaspace.panels.common :refer [panel-template panels]]))


(defn not-found-panel
  []
  [panel-template
   (fn []
     [:div
      [:h1 "NOT FOUND"]])])
(defmethod panels :default [] [not-found-panel])