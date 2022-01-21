(ns ligaspace.platform.panel.main
  (:require [re-frame.core :as rf]
            [ligaspace.platform.routes :refer [panels]]
            [ligaspace.platform.common.reframe.router]
            [ligaspace.platform.common.reframe.misc]
            [ligaspace.platform.common.reframe.security]
            [ligaspace.platform.panel.table.view]
            ["antd" :as antd]
            ["@ant-design/icons" :as antdi]
            [reagent.core :as r]))

(def avatar-dropdown-menu
  [:> antd/Menu
   [:> antd/Menu.Item
    {:icon (r/create-element antdi/LogoutOutlined)
     :key 1}
    [:a
     {:on-click #(rf/dispatch [:security/logout-user])} "Wyloguj"]]])

(defn- header
  []
  [:> antd/Layout.Header
   {:style {:position "fixed"
            :zIndex 1
            :width "100%"}}
   [:> antd/Row
    {:justify "space-between"}
    [:> antd/Col
     [:div
      {:class "logo"}
      [:> antd/Image
       {:preview false
        :src "http://localhost:5000/static/attlasian.png"}]]]
    [:> antd/Col
     [:> antd/Menu
      {:mode "horizontal"
       :theme "dark"}]]
    [:> antd/Col
     [:> antd/Dropdown
      {:overlay (r/as-element avatar-dropdown-menu)
       :trigger ["click"]
       :placement "bottomRight"}
      [:> antd/Avatar
       {:icon (r/create-element antdi/UserOutlined)}]]]]])

(defn- sider
  [active-panel]
  [:> antd/Layout.Sider
   {:breakpoint "lg"
    :collapsedWidth "0"
    :style {:margin-top 64}}
   [:> antd/Menu
    {:theme "light"
     :mode "inline"
     :selectedKeys [(case active-panel
                      :table "1"
                      :default "1")]}
    [:> antd/Menu.Item
     {:key 1
      :icon (r/create-element antdi/TableOutlined)} "Tabela"]]])

(defn- content
  [active-panel-ratom]
  [:> antd/Layout.Content
   {:style {:margin "24px 16px 0"
            :margin-top 64}}
   (panels @active-panel-ratom)])

(defn app-frame
  [active-panel-ratom]
  [:> antd/Layout
   [header]
   [:> antd/Layout
    {:style {:height "100vh"}}
    [sider @active-panel-ratom]
    [content active-panel-ratom]]])

(defn main-panel []
  (let [active-panel (rf/subscribe [:router/active-panel])]
    (fn []
      [:div
       [app-frame active-panel]])))