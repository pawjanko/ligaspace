(ns ligaspace.panels.not-found
  (:require
   [ligaspace.panels.common :refer [panels]]
   [ligaspace.common.styles :as styles]
   [ligaspace.common.defaults :as defaults]))


(defn not-found-panel
  []
  [:div.ui.one.column.stackable.center.aligned.page.grid
   [:div.column.twelve.wide
    {:style styles/margin-top-150}


    [:a {:href "/teams"}
     [:img.ui.medium.centered.image {:src defaults/ligaspace-logo-url-black}]]
    [:h1 {:style styles/margin-top-150} "404"]
    [:h2 {:style styles/margin-top-150}
     "Nie znaleziono takiej strony"]
    [:h2 ":("]]])
(defmethod panels :default [] [not-found-panel])