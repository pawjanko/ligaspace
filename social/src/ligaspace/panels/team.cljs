(ns ligaspace.panels.team
  (:require
   [ligaspace.panels.common :refer [panels]]
   [ligaspace.components.common :refer [top-bar-wrapper title-container-wrapper]]
   [ligaspace.panels.teams :refer [teams-bread-crumbs]]
   [fork.re-frame :as fork]
   [re-frame.core :as re-frame]
   [ligaspace.state.common.teams.events :as teams-events]
   [ligaspace.components.forms :as forms]
   [ligaspace.state.common.navigation.events :as nav-events]
   [ligaspace.common.styles :as styles]))


(defn team-panel []
  [top-bar-wrapper 
   [:div
    [:div.ui.stackable.one.column.grid.container>div.column
     [:div.ui.stackable.two.column.grid.container
      [:div.column [:div
                    [:img.ui.medium.rounded.image {:src "http://localhost:5000/static/profile.webp"}]
                    [:h1 "Najlepsza drużyna abbc sdfsdf sdslfjsdklfjsdkljf sdlkfjsklfjlskd dfsdf"]
                    [:h3 "~ najleszpa"]]]
      [:div.column [:div
                    [:div.ui.styled.fluid.accordion
                     [:div.title {:style styles/margin-bottom-60} [:i.dropdown.icon] "Dodaj gracza"]
                     [:div.content
                      [:p
                       "A dog is a type of domesticated animal. Known for its loyalty and faithfulness, it can be found as a welcome guest in many households across the world."]]]
                    [:h1 {:style styles/margin-bottom-30} "Zawodnicy"]
                    [:div.ui.middle.aligned.huge.list
                     [:div.item {:style styles/margin-bottom-10}
                      [:img.ui.avatar.image {:src "http://localhost:5000/static/profile.webp"}]
                      [:div.content [:a.header "Paweł Nowak"]]]
                     [:div.item {:style styles/margin-bottom-10}
                      [:img.ui.avatar.image {:src "http://localhost:5000/static/profile.webp"}]
                      [:div.content [:a.header "Stevie Feliciano"]]]
                     [:div.item {:style styles/margin-bottom-10}
                      [:img.ui.avatar.image {:src "http://localhost:5000/static/profile.webp"}]
                      [:div.content [:a.header "Elliot Fu"]]]]]]]]]])

(defmethod panels :team-panel [] [team-panel])