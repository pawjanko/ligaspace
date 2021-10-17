(ns ligaspace.panels.teams
  (:require
   [ligaspace.panels.common :refer [panels]]
   [ligaspace.state.common.teams.subs :as teams-subs]
   [ligaspace.state.common.navigation.events :as nav-events]
   [ligaspace.components.messages :refer [error-message]]
   [ligaspace.components.common :refer [top-bar-wrapper title-container-wrapper]]
   [re-frame.core :as re-frame]))


(def teams-bread-crumbs [{:icon :i.user.friends.icon
                          :name "Zespoły"
                          :url  :teams}])

(def bread-crumbs-config teams-bread-crumbs)


(def -team-card-styles
  {:style {:max-width 170 :min-width 150}})

(defn -new-team []
  (let [on-click #(re-frame/dispatch [::nav-events/navigate :create-team])]
    [:div.ui.card (merge -team-card-styles
                         {:on-click on-click})
     [:div.content
      [:a.header  "Stwórz zespół"]]
     [:a.image
      [:img {:style {:padding 30} :src "http://localhost:5000/static/plus-solid.svg"}]]]))

(defn -loading-team []
  [:div.ui.loading.card -team-card-styles
   [:a.image
    {:href "#"}
    [:img]]
   [:div.content
    [:a.header {:href "#"} "Ładowanie..."]]])

(defn -team [picture-url name]
  [:div.ui.card -team-card-styles
   [:a.image
    {:href "#"}
    [:img {:src picture-url}]]
   [:div.content
    [:a.header {:href (str "/teams/" name)} name]]]) ;; TODO

(defn -teams []
  (let [loading (re-frame/subscribe [::teams-subs/is-loading])
        items (re-frame/subscribe [::teams-subs/items])]
    (fn []
      [:div.ui.three.cards
       [-new-team]
       (when @loading [-loading-team])
       (for [item @items] ^{:key item}
            [-team (:picture-url item) (:name item)])])))


(defn teams-panel []
  (let [is-error (re-frame/subscribe [::teams-subs/is-teams-fetch-fail])]
    [top-bar-wrapper
     [title-container-wrapper {:bread-crumbs-config bread-crumbs-config
                               :title-icon :i.user.friends.icon
                               :title "Zespoły"}
      [:div
       (when @is-error
         [error-message
          "Nie udało się pobrać zespołów"
          "Prosimy odświerzyć stornę, by spróbować ponownie"])
       [-teams]]]]))

(defmethod panels :teams-panel [] [teams-panel])
