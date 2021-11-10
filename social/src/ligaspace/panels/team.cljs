(ns ligaspace.panels.team
  (:require
   [ligaspace.panels.common :refer [panels]]
   [ligaspace.components.common :refer [top-bar-wrapper title-container-wrapper]]
   [ligaspace.panels.teams :refer [teams-bread-crumbs]]
   [fork.re-frame :as fork]
   [re-frame.core :as re-frame]
   [ligaspace.state.common.teams.events :as teams-events]
   [ligaspace.components.forms :as forms]
   [ligaspace.state.common.navigation.events :as nav-events]))


(defn team-panel []
  [top-bar-wrapper
   #_[:div
      [:p "Najlepsi"]
      [:div.ui.divider]
      [:p "foo"]]


   #_[:div.ui.segment
      [:div.ui.two.column.very.relaxed.grid
       [:div.column [:h1 "foooo"]]
       [:div.column [:h1 "fooo"]]]
      [:div.ui.vertical.divider "and"]]


   [:div
    [:div.ui.stackable.one.column.grid.container
     [:div.column
      [:div.ui.stackable.two.column.grid.container
       [:div.column [:div.ui.compact.segment
                     [:img.ui.medium.rounded.image {:src "http://localhost:5000/static/profile.webp"}]
                     [:h1 "Najlepsza drużyna"]
                     [:h3 "~ najleszpa"]]]
       [:div.column [:div
                     [:div.ui.styled.fluid.accordion
                      [:div.title [:i.dropdown.icon] "Dodaj gracza"]
                      [:div.content
                       [:p
                        "A dog is a type of domesticated animal. Known for its loyalty and faithfulness, it can be found as a welcome guest in many households across the world."]]]
                     [:h1 "Zawodnicy"]
                     [:div.ui.middle.aligned.huge.divided.list
                      [:div.item
                       [:img.ui.avatar.image {:src "http://localhost:5000/static/profile.webp"}]
                       [:div.content [:a.header "http://localhost:5000/static/profile.webp"]]]
                      [:div.item
                       [:img.ui.avatar.image {:src "http://localhost:5000/static/profile.webp"}]
                       [:div.content [:a.header "Stevie Feliciano"]]]
                      [:div.item
                       [:img.ui.avatar.image {:src "http://localhost:5000/static/profile.webp"}]
                       [:div.content [:a.header "Elliot Fu"]]]]]]]]]]])

(defmethod panels :team-panel [] [team-panel])