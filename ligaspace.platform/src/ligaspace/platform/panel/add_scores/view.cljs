(ns ligaspace.platform.panel.add-scores.view
  (:require [ligaspace.platform.routes :as routes]
            ["antd" :as antd]
            ["@ant-design/icons" :as antdi]))


(defn add-scores-panel []
  [:div
   [:> antd/PageHeader
    {:title "Nadchodzące spotkania"
     :subTitle "Spotkania mające nadejsć"}]
   [:> antd/Row
    [:> antd/Col
     {:lg {:span 2}}]
    [:> antd/Col
     {:lg {:span 20}}
     #_[:> antd/Table
        {:columns columns
         :style {:margin-top 20}
         :dataSource data
         :scroll {:x 600}
         :pagination {:position ["none" "none"]}}]]
    [:> antd/Col
     {:lg {:span 2}}]]])

(defmethod routes/panels :add-scores [] [add-scores-panel])