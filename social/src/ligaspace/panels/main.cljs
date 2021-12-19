(ns ligaspace.panels.main
  (:require
   [ligaspace.state.common.navigation.subs :as nav-subs]
   [re-frame.core :as re-frame]   
   [ligaspace.panels.user]
   [ligaspace.panels.teams]
   [ligaspace.panels.new-team]
   [ligaspace.panels.team]   
   [ligaspace.panels.link]
   [ligaspace.panels.not-found]
   [ligaspace.panels.common :refer [panels]]))


(defn main-panel []
  (let [active-panel (re-frame/subscribe [::nav-subs/active-panel])]
    (panels @active-panel)))
