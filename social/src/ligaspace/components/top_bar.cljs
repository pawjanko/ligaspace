(ns ligaspace.components.top-bar
  (:require
   [re-frame.core :as re-frame]
   [reagent.core :as reagent]
   [reagent.dom :as rdom]
   [ligaspace.state.common.navigation.subs :as nav-subs]
   [ligaspace.state.common.security.subs :as security-subs]
   [ligaspace.state.common.navigation.events :as nav-events]
   [ligaspace.state.common.security.events :as security-events]))


(defn -drop-down
  [active-panel]
  (reagent/create-class
   {:component-did-mount
    (fn [this]
      (.dropdown (js/$ (rdom/dom-node this))))
    :reagent-render
    (fn [active-panel]
      [:div.ui.dropdown.item {:style {:min-width "7em"}} [:img.ui.mini.rounded.image {:src "http://localhost:5000/static/profile.webp"}] [:i.dropdown.icon]
       [:div.menu
        [:a.item {:on-click #(re-frame/dispatch [::nav-events/navigate [:profile]])
                  :class (when (= @active-panel :profile-panel) "active")} "Profil"]
        [:div.item {:on-click #(re-frame/dispatch [::nav-events/navigate [:settings]])
                    :class (when (= @active-panel :settings-panel) "active")} "Ustawienia"]
        [:div.divider]
        [:div.item {:on-click #(re-frame/dispatch [::security-events/logout-user])} "Wyloguj"]]])}))

(defn -top-bar-device
  [device active-panel user-info]
  [:div.ui.grid
   [:div.column {:class (case device :tablet-computer "tablet computer only" :mobile "mobile only")}
    [:div.row
     [:div.ui.inverted.segment
      [:div.ui.inverted.secondary.menu
       [:a.item {:on-click #(re-frame/dispatch [::nav-events/navigate [:teams]])}
        [:img.ui.image {:class (case device :tablet-computer "small" :mobile "tiny")
                        :src "http://127.0.0.1:5000/static/LIGASPACE.svg"}]]
       (if (not (nil? @user-info))
         [:div.right.menu
          [:a.item  {:on-click #(re-frame/dispatch [::nav-events/navigate [:teams]])
                     :class    (when (= @active-panel :teams-panel) "active")} [:i.user.friends.icon] (when (= device :tablet-computer) "DRUŻYNY")]
          [:a.item {:on-click #(re-frame/dispatch [::nav-events/navigate [:leagues]])
                    :class (when (= @active-panel :leagues-panel) "active")} [:i.sitemap.icon] (when (= device :tablet-computer) "LIGI")]
          [-drop-down active-panel]]
         [:div.right.menu
          [:div.item
           [:button.ui.compact.button "Zaloguj"]]
          [:div.item
           [:button.ui.compact.primary.button "Zarejestruj"]]])]]]]])




(defn top-bar
  []
  (let [active-panel (re-frame/subscribe [::nav-subs/active-panel])
        user-info (re-frame/subscribe [::security-subs/user-info])]
    (fn []
      [:div
       [-top-bar-device :tablet-computer active-panel user-info]
       [-top-bar-device :mobile active-panel user-info]])))


