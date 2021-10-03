(ns ligaspace.panels.teams
  (:require
   [ligaspace.panels.common :refer [panel-template panels]]))


(def -team-card-styles
  {:style {:max-width 170 :min-width 130}})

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
    [:a.header {:href "#"} "Loading..."]]])

(defn -team []
  [:div.ui.card -team-card-styles
   [:a.image
    {:href "#"}
    [:img {:src "http://localhost:5000/static/profile.webp"}]]
   [:div.content
    [:a.header {:href "#"} "Steve Jobes"]]])


(defn -teams []
  [:div.ui.three.cards
   {:style {:margin-top 30}}
   [-new-team]
   [-loading-team]
   [-team]
   [-team]
   [-team]
   [-team]
   [-team]
   [-team]])

(defn teams-panel []
  [panel-template
   (fn []
     [:div
      [:div.ui.stackable.one.column.grid.centered.container
       [:div.column
        [:h1.ui.header [:i.user.friends.icon]
         [:div.content "Zespoły"]]]
       [-teams]]])])
(defmethod panels :teams-panel [] [teams-panel])



#_(def to-delete [:h5 "Team name"]
    [:div.ui.fluid.input
     [:input {:placeholder "Search...", :type "text"}]])