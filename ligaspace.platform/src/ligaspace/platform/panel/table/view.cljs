(ns ligaspace.platform.panel.table.view 
  (:require [ligaspace.platform.routes :as routes]))

(defn table-panel []
  (let [name "foo"]
    [:div
     [:p "foo"]]))

(defmethod routes/panels :table [] [table-panel])