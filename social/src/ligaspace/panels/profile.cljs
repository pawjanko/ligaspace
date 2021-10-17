(ns ligaspace.panels.profile
  (:require
   [ligaspace.panels.common :refer [panels]]
   [ligaspace.components.common :refer [top-bar-wrapper title-container-wrapper]]))


(defn profile-panel []
  [top-bar-wrapper
   [:div
    [:h1 "Profile"]
    [:h1 "Profile"]
    [:h1 "Profile"]]])
(defmethod panels :profile-panel [] [profile-panel])