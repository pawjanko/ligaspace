(ns ligaspace.panels.create-team
  (:require
   [ligaspace.panels.common :refer [panels]]
   [ligaspace.components.common :refer [top-bar-wrapper title-container-wrapper]]
   [ligaspace.panels.teams :refer [teams-bread-crumbs]]))



(def bread-crumbs-config (conj teams-bread-crumbs
                               {:name "Stwórz zespół"}))



(defn create-team-panel []
  [top-bar-wrapper
   [title-container-wrapper {:bread-crumbs-config bread-crumbs-config
                             :title-icon :i.plus.icon
                             :title "Stwórz zespół"} 
    [:div
     [:p "foo bar"]]]])

(defmethod panels :create-team-panel [] [create-team-panel])

