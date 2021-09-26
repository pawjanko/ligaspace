(ns ligaspace.components.top-bar
  (:use [jayq.core :only [$]])
  (:require
   [re-frame.core :as re-frame]
   [reagent.core :as reagent]
   [ligaspace.subs :as subs]))


(defn -top-bar-device
  [device active-panel]
  [:div.ui.grid
   [:div.column {:class (case device :tablet-computer "tablet computer only" :mobile "mobile only")}
    [:div.row
     [:div.ui.inverted.segment
      [:div.ui.inverted.secondary.menu
       [:a.item {:on-click #(re-frame/dispatch [:ligaspace.events/navigate :teams])}
        [:img.ui.image {:class (case device :tablet-computer "small" :mobile "tiny")
                        :src "http://127.0.0.1:5000/static/LIGASPACE.svg"}]]
       [:div.right.menu
        [:a.item  {:on-click #(re-frame/dispatch [:ligaspace.events/navigate :teams])
                   :class    (when (= @active-panel :teams-panel) "active")}
         [:i.user.friends.icon] (when (= device :tablet-computer) "ZESPOŁY")]
        [:a.item {:on-click #(re-frame/dispatch [:ligaspace.events/navigate :leagues])
                  :class (when (= @active-panel :leagues-panel) "active")}
         [:i.sitemap.icon] (when (= device :tablet-computer) "LIGI")]
        [:div.ui.dropdown.item {:style {:min-width "7em"}}
         [:img.ui.mini.rounded.image {:src "http://localhost:5000/static/profile.webp"}]
         [:i.dropdown.icon]
         [:div.menu
          [:a.item {:on-click #(re-frame/dispatch [:ligaspace.events/navigate :profile])
                    :class (when (= @active-panel :profile-panel) "active")} "Profil"]
          [:div.item {:on-click #(re-frame/dispatch [:ligaspace.events/navigate :settings])
                      :class (when (= @active-panel :settings-panel) "active")} "Ustawienia"]
          [:div.divider]
          [:div.item {:on-click #(re-frame/dispatch [:ligaspace.security.events/logout-user])} "Wyloguj"]]]]]]]]])

(defn top-bar
  []
  (reagent/create-class
   {:component-did-mount
    (fn [] (.dropdown ($ :.ui.dropdown)))
    :reagent-render
    (fn []
      (let [active-panel (re-frame/subscribe [::subs/active-panel])]
        [:div
         [-top-bar-device :tablet-computer active-panel]
         [-top-bar-device :mobile active-panel]]))}))


