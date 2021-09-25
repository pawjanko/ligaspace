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

(defn home-panel []
  (let [name (re-frame/subscribe [::subs/name])]
    [:div
     [:h1
      (str "Hello from " @name ". This is the Home Page.eeeeeeeeeeXs")]

     [:div
      [:a {:on-click #(re-frame/dispatch [::events/navigate :leagues])}
       "go to About Page"]]]))

(defmethod routes/panels :home-panel [] [home-panel])


(defn leagues-panel []
  (reagent/create-class
   {:component-did-mount
    (fn [] (.sticky ($ :.ui.sticky) (clj->js {:context "#context"})))
    :reagent-render
    (fn []
      [:div
       [:div.ui.sticky
        [top-bar]]
       [:div#context {:style {:margin-top 10}}
        (for [x (range 100)]  ^{:key x} [:h1 "foo"])]])}))

(defmethod routes/panels :leagues-panel [] [leagues-panel])

(defn main-panel []
  (let [active-panel (re-frame/subscribe [::subs/active-panel])]
    (routes/panels @active-panel)))
