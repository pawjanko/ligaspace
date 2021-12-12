(ns ligaspace.panels.teams
  (:require
   [ligaspace.panels.common :refer [panels]]
   [ligaspace.state.common.teams.subs :as teams-subs]
   [ligaspace.state.common.navigation.events :as nav-events]
   [ligaspace.components.messages :refer [error-message]]
   [ligaspace.components.common :refer [top-bar-wrapper title-container-wrapper]]
   [re-frame.core :as re-frame]
   [ligaspace.common.styles :as styles]))


(def teams-bread-crumbs [{:icon :i.user.friends.icon
                          :name "Drużyny"
                          :url  :teams}])

(def bread-crumbs-config teams-bread-crumbs)


(def team-card-styles
  {:style {:min-width 150 :min-height 220
           :max-width 200 :max-height 270} #_(merge styles/min-width-150 styles/max-width-170)})

(defn -new-team []
  (let [on-click #(re-frame/dispatch [::nav-events/navigate [:new-team]])]
    [:div.ui.card (merge team-card-styles
                         {:on-click on-click})
     [:div.content
      [:a.header  "Stwórz drużynę"]]
     [:a.image
      [:img {:style styles/padding-30 :src "http://localhost:5000/static/plus.png"}]]]))

(defn loading-team []
  [:div.ui.loading.card team-card-styles
   [:a.image
    {:href "#"}
    [:img]]
   [:div.content
    [:a.header {:href "#"} "Ładowanie..."]]])

(defn team [logo-url handle name]
  (let [url  (str "/teams/" handle)]
    [:div.ui.card team-card-styles
     [:a.image
      {:href url}
      [:img.ui.tiny.image
       (if logo-url
         {:src logo-url}
         {:style styles/padding-30
          :src   "http://127.0.0.1:5000/static/users-solid.png"})]] ; TODO
     [:div.content
      [:a.header {:href url} name]]]))

(defn teams []
  (let [loading (re-frame/subscribe [::teams-subs/fetching-teams?])
        items (re-frame/subscribe [::teams-subs/teams])]
    (fn []
      [:div.ui.three.cards
       [-new-team]
       (when @loading [loading-team])
       (for [item @items] ^{:key item}
            [team (:logo-url item) (:handle item) (:name item)])])))


(defn teams-panel []
  (let [is-error (re-frame/subscribe [::teams-subs/fetch-teams-failure?])]
    [top-bar-wrapper
     [title-container-wrapper {:bread-crumbs-config bread-crumbs-config
                               :title-icon :i.user.friends.icon
                               :title "Drużyny"}
      [:div
       (when @is-error
         [error-message
          "Nie udało się pobrać drużyn"
          "Prosimy odświerzyć stornę, by spróbować ponownie"])
       [teams]]]]))

(defmethod panels :teams-panel [] [teams-panel])
