(ns ligaspace.panels.teams
  (:require
   [ligaspace.panels.common :refer [panel-template panels]]
   [ligaspace.state.common.teams.subs :as teams-subs]
   [ligaspace.components.messages :refer [error-message]]
   [re-frame.core :as re-frame]))


(def -team-card-styles
  {:style {:max-width 170 :min-width 150}})

(defn -new-team []
  [:div.ui.card -team-card-styles
   [:div.content
    [:a.header {:href "#"} "Stwórz zespół"]]
   [:a.image
    {:href "#"}
    [:img {:style {:padding 30} :src "http://localhost:5000/static/plus-solid.svg"}]]])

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
    [panel-template
     (fn []
       [:div
        [:div.ui.stackable.one.column.grid.container
         [:div.column
          [:h1.ui.header {:style {:padding-bottom 30}}
           [:i.user.friends.icon] [:div.content "Zespoły"]]
          (when @is-error
            [error-message "Nie udało się pobrać zespołów"
             "Prosimy odświerzyć stornę, by spróbować ponownie"])]


         [-teams]]])]))

(defmethod panels :teams-panel [] [teams-panel])
