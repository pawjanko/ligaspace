(ns ligaspace.platform.panel.table.view
  (:require [ligaspace.platform.routes :as routes]
            ["antd" :as antd]
            ["@ant-design/icons" :as antdi]
            [reagent.core :as r]))


(defn render-text-field
  [^js text]
  (r/as-element [:div text]))

(def team-name "team-name")
(def plays-count "plays-count")
(def points "points")
(def wins "wins")
(def draws "draws")
(def losses "losses")

(def columns
  [{:title "Nazwa"
    :dataIndex team-name
    :key team-name
    :render render-text-field
    :fixed "left"}
   {:title "Spotkań"
    :dataIndex plays-count
    :key plays-count
    :render render-text-field}
   {:title "Punkty"
    :dataIndex points
    :key points
    :render render-text-field}
   {:title "Wygrane"
    :dataIndex wins
    :key wins
    :render render-text-field}
   {:title "Remisy"
    :dataIndex draws
    :key draws
    :render render-text-field}
   {:title "Przegrane"
    :dataIndex losses
    :key losses
    :render render-text-field}])

(def data
  [{:key "1"
    team-name "FC Ulani"
    plays-count "10"
    points "11"
    wins "12"
    draws "13"
    losses "14"}
   {:key "2"
    team-name "Białystok Króle"
    plays-count "10"
    points "11"
    wins "12"
    draws "13"
    losses "14"}
   {:key "3"
    team-name "Legia Farszawa"
    plays-count "10"
    points "11"
    wins "12"
    draws "13"
    losses "14"}
   {:key "4"
    team-name "FC Raz Dwa Trzy"
    plays-count "10"
    points "11"
    wins "12"
    draws "13"
    losses "14"}
   {:key "5"
    team-name "Białystok Chuje"
    plays-count "10"
    points "11"
    wins "12"
    draws "13"
    losses "14"}
   {:key "6"
    team-name "Hehe"
    plays-count "10"
    points "11"
    wins "12"
    draws "13"
    losses "14"}])


(defn table-panel []
  [:div
   [:> antd/PageHeader
    {:title "Tabela ligi"
     :subTitle "Stan tabeli na dzisiaj"}]
   [:> antd/Row
    [:> antd/Col
     {:lg {:span 2}}]
    [:> antd/Col
     {:lg {:span 20}}
     [:> antd/Table
      {:columns columns
       :style {:margin-top 20}
       :dataSource data
       :scroll {:x 600}
       :pagination {:position ["none" "none"]}}]]
    [:> antd/Col
     {:lg {:span 2}}]]])

(defmethod routes/panels :table [] [table-panel])