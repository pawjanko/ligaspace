(ns ligaspace.platform.panel.main
  (:require [re-frame.core :as re-frame]
            [ligaspace.platform.routes :refer [panels]]
            [ligaspace.platform.common.reframe.router]
            [ligaspace.platform.common.reframe.misc]
            [ligaspace.platform.common.reframe.security]
            [ligaspace.platform.panel.table.view]))

(defn main-panel []
  (let [active-panel (re-frame/subscribe [:router/active-panel])]
    (panels @active-panel)))