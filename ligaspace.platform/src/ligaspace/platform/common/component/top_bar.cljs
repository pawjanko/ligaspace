(ns ligaspace.platform.common.component.top-bar
  (:require 
            [reagent.core :as reagent]
            [reagent.dom :as rdom]
            #_[ligaspace.state.common.navigation.subs :as nav-subs]
            #_[ligaspace.state.common.security.subs :as security-subs]
            #_[ligaspace.state.common.navigation.events :as nav-events]
            #_[ligaspace.state.common.security.events :as security-events]
            #_[ligaspace.common.defaults :as defaults]
            #_[ligaspace.common.styles :as styles]))


(defn- drop-down
  [user-info]
  (reagent/create-class
   {:component-did-mount
    (fn [this]
      (.dropdown (js/$ (rdom/dom-node this))))
    :reagent-render
    (fn [active-panel]
      [:div.ui.dropdown.item {:style {:min-width "7em"}}
       [:img.ui.mini.rounded.image {:src nil #_defaults/profile-logo-url-white}] [:i.dropdown.icon]
       [:div.menu
        [:a.item {
                ;;   :on-click #(re-frame/dispatch [::nav-events/navigate [:user :username (:username user-info)]])
                  :class    (when (= @active-panel :profile-panel) "active")} "Profil"]
        [:div.divider]
        [:div.item 
        ;;  {:on-click #(re-frame/dispatch [::security-events/logout-user])}
         "Wyloguj"]]])}))

(defn- top-bar-for-device
  [device active-panel user-info]
  [:div.ui.grid
   [:div.column {:class (case device :tablet-computer "tablet computer only" :mobile "mobile only")}
    [:div.row
     [:div.ui.inverted.segment
      [:div.ui.inverted.secondary.menu
       [:a.item 
        ;; {:on-click #(re-frame/dispatch [::nav-events/navigate [:teams]])}
        [:img.ui.image {:class (case device :tablet-computer "small" :mobile "tiny")
                        :src nil #_defaults/ligaspace-logo-url-white}]]
       (if (not (nil? @user-info))
         [:div.right.menu
          [:a.item  {
                    ;;  :on-click #(re-frame/dispatch [::nav-events/navigate [:teams]])
                     :class    (when (= @active-panel :teams-panel) "active")} [:i.user.friends.icon] (when (= device :tablet-computer) "DRUŻYNY")]
          [drop-down @user-info]]
         [:div.right.menu
          [:div.item
           [:button.ui.compact.button {#_:style #_styles/margin-right-10
                                    ;;    :on-click d#(re-frame/dispatch [::security-events/register-user])
                                       } "Zarejestruj"]
           [:button.ui.compact.primary.button
            ;; {:on-click #(re-frame/dispatch [::security-events/login-user])}
            "Zaloguj"]]])]]]]])




(defn top-bar
  []
  (let [active-panel nil
        user-info nil]
    (fn []
      [:div
       [top-bar-for-device :tablet-computer active-panel user-info]
       [top-bar-for-device :mobile active-panel user-info]])))