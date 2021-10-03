(ns ligaspace.panels.main
  (:require
   [ligaspace.state.common.navigation.subs :as nav-subs]
   [re-frame.core :as re-frame]
   [ligaspace.panels.common :refer [panels]]
   [ligaspace.panels.leagues]
   [ligaspace.panels.profile]
   [ligaspace.panels.teams]
   [ligaspace.panels.settings]
   [ligaspace.panels.not-found]))


(defn main-panel []
  (let [active-panel (re-frame/subscribe [::nav-subs/active-panel])]
    (panels @active-panel)))