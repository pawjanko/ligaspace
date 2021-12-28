(ns ligaspace.panels.not-found
  (:require
   [ligaspace.panels.common :refer [panels]]
   [ligaspace.components.common :refer [top-bar-wrapper]]
   [ligaspace.common.styles :as styles]))


(defn not-found-panel
  []
  [:div.ui.one.column.stackable.center.aligned.page.grid
   [:div.column.twelve.wide
    {:style styles/margin-top-150}
    [:img.ui.image {:src "http://127.0.0.1:5000/static/LIGASPACE.svg"}]
    [:h1 "Nie znaleziono takiej strony"]
    [:h1 ":("]]])
(defmethod panels :default [] [not-found-panel])