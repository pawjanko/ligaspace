(ns ligaspace.platform.panel.table.view
  (:require [ligaspace.platform.routes :as routes]
            ["antd" :as antd]
            ["@ant-design/icons" :as antdi]
            [reagent.core :as r]))



(defn table-panel []
  [:div
   [:p "Fooooooo"]
   [:p "Fooooooo"]
   [:p "Fooooooo"]
   [:p "Fooooooo"]
   [:p "Fooooooo"]
   [:p "Fooooooo"]
   [:p "Fooooooo"]
   [:p "Fooooooo"]
   [:p "Fooooooo"]])

(defmethod routes/panels :table [] [table-panel])