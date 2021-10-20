(ns ligaspace.panels.new-team
  (:require
   [ligaspace.panels.common :refer [panels]]
   [ligaspace.components.common :refer [top-bar-wrapper title-container-wrapper]]
   [ligaspace.panels.teams :refer [teams-bread-crumbs]]))



(def bread-crumbs-config (conj teams-bread-crumbs
                               {:name "Stwórz zespół"}))



(defn new-team-panel []
  [top-bar-wrapper
   [title-container-wrapper {:bread-crumbs-config bread-crumbs-config
                             :title-icon :i.plus.icon
                             :title "Stwórz zespół"} 
    [:div
     [:p "foo bar"]]]])

(defmethod panels :new-team-panel [] [new-team-panel])

