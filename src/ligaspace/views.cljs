(ns ligaspace.views
  (:require
   [re-frame.core :as re-frame]
   [ligaspace.events :as events]
   [ligaspace.routes :as routes]
   [ligaspace.subs :as subs]
   ["keycloak-js" :as keycloak-js]))

(defn home-panel []
  (let [name (re-frame/subscribe [::subs/name])]
    [:div
     [:h1
      (str "Hello from " @name ". This is the Home Page.eeeeeeeeeeXs")]

     [:div
      [:a {:on-click #(re-frame/dispatch [::events/navigate :about])}
       "go to About Page"]]]))

(defmethod routes/panels :home-panel [] [home-panel])

(defn top-bar []
  [:div {:class "ui inverted segment"}
   [:div {:class "ui inverted secondary menu"}
    [:a {:class "disabled item"} "LIGASPACE"]
    [:a {:class "active item"} "LIGI"]
    [:a {:class "item"} "ZESPOŁY"]]])

(defn leagues-panel []
  ;; [:div [top-bar] [:p (.log js/console (js/Keycloak.))]]
  ;; [:div [top-bar] [:p (.log js/console "lodash" (.keycloak-js (clj->js {})) js/console)]])
  [:div [top-bar] [:p (.log js/console "lodash" (keycloak-js (clj->js {})) js/console)]])

(defmethod routes/panels :leagues-panel [] [leagues-panel])

(defn main-panel []
  (let [active-panel (re-frame/subscribe [::subs/active-panel])]
    (routes/panels @active-panel)))
