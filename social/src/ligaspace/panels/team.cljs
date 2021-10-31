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
   [title-container-wrapper {:bread-crumbs-config nil
                             :title-icon :i.plus.icon
                             :title "foo"}
    [:div]]])

(defmethod panels :team-panel [] [team-panel])