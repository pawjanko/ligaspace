(ns ligaspace.panels.common
  (:use
   [jayq.core :only [$]])
  (:require 
   [reagent.core :as reagent]
   [ligaspace.components.top-bar :refer [top-bar]]))


(defmulti panels identity)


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
