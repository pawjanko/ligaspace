(ns ligaspace.panels.common
  (:require
   [reagent.core :as reagent]
   [ligaspace.components.top-bar :refer [top-bar]]
   [reagent.dom :as rdom]))


(defmulti panels identity)


(defn -sticky-top-bar []
  (reagent/create-class
   {:component-did-mount
    (fn [this] (.sticky (js/$ (rdom/dom-node this)) (clj->js {:context "#context"})))
    :reagent-render
    (fn []
      [:div.ui.sticky
       [top-bar]])}))

(defn panel-template
  [panel]
  (fn []
    [:div
     [-sticky-top-bar]
     [:div#context {:style {:margin-top 150}}
      [panel]]]))
