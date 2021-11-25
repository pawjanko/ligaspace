(ns ligaspace.components.common
  (:require [ligaspace.routes :refer [url-for]]
            [reagent.dom :as rdom]
            [reagent.core :as reagent]
            [ligaspace.components.top-bar :refer [top-bar]]
            [ligaspace.common.styles :as styles]))


(defn bread-crumbs
  [breadcrumb-maps]
  (if (> (count breadcrumb-maps) 1) (-> (reduce (fn [outer-div {:keys [icon name url]}]
                                                  (conj outer-div
                                                        [icon]
                                                        [:a.section {:href (url-for url)} name]
                                                        [:i.right.chevron.icon.divider]))
                                                [:div.ui.large.breadcrumb {:style styles/padding-bottom-10}]
                                                (drop-last breadcrumb-maps))
                                        (conj [:div.active.section (:name (last breadcrumb-maps))]))
      nil))

(defn -sticky-top-bar []
  (reagent/create-class
   {:component-did-mount
    (fn [this] (.sticky (js/$ (rdom/dom-node this)) (clj->js {:context "#context"
                                                              :observeChanges true})))
    :reagent-render
    (fn []
      [:div.ui.sticky
       [top-bar]])}))

(defn top-bar-wrapper
  [inner]
  [:div
   [-sticky-top-bar]
   [:div#context {:style styles/margin-top-150}
    [(fn [] inner)]]])


(defn title-container-wrapper
  [{:keys [bread-crumbs-config title-icon title]} inner]
  [:div
   [:div.ui.stackable.one.column.grid.container
    [:div.column
     [bread-crumbs bread-crumbs-config]
     [:h1.ui.header {:style styles/padding-bottom-30}
      [title-icon] [:div.content title]]
     [(fn [] inner)]]]])


(defn loader-centered
  []
  [:div.ui.active.centered.inline.text.loader "Ładowanie..."])

(defn loader-left
  []
  [:div.ui.active.inline.text.loader "Ładowanie..."])