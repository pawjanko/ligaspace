(ns ligaspace.components.top-bar
  (:use [jayq.core :only [$]])
  (:require
   [re-frame.core :as re-frame]
   [reagent.core :as reagent]))


(defn top-bar
  []
  (reagent/create-class
   {:component-did-mount
    (fn [] (.dropdown ($ :.ui.dropdown)))
    :reagent-render
    (fn []
      [:div
       [:div.ui.grid
        [:div.column.tablet.computer.only
         [:div.row
          [:div.ui.inverted.segment
           [:div.ui.inverted.secondary.menu
            [:div.item
             [:img.ui.small.image {:src "http://127.0.0.1:5000/static/LIGASPACE.svg"}]]
            [:div.right.menu
             [:a.item  [:i.user.friends.icon] "ZESPOŁY"]
             [:a.active.item [:i.sitemap.icon] "LIGI"]
             [:div.ui.right.dropdown.item ; TODO can be component
              [:img.ui.mini.rounded.image {:src "http://localhost:5000/static/profile.webp"}]
              [:i.dropdown.icon]
              [:div.menu
               [:div.item "Profil"]
               [:div.item "Ustawienia"]
               [:div.divider]
               [:div.item {:on-click #(re-frame/dispatch [:ligaspace.security.events/logout-user])} "Wyloguj"]]]]]]]]]
       [:div.ui.grid
        [:div.column.mobile.only
         [:div.row
          [:div.ui.inverted.segment
           [:div.ui.inverted.secondary.menu
            [:div.item
             [:img.ui.tiny.image {:src "http://127.0.0.1:5000/static/LIGASPACE.svg"}]]
            [:div.right.menu
             [:a.item  [:i.user.friends.icon]]
             [:a.active.item [:i.sitemap.icon]]
             [:div.ui.right.dropdown.mini.item ; TODO can be component
              [:img.ui.mini.rounded.image {:src "http://localhost:5000/static/profile.webp"}]
              ;; [:i.dropdown.icon]
              [:div.menu
               [:div.item "Profil"]
               [:div.item "Ustawienia"]
               [:div.divider]
               [:div.item {:on-click #(re-frame/dispatch [:ligaspace.security.events/logout-user])} "Wyloguj"]]]]]]]]]])}))