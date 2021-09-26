(ns ligaspace.panels.profile
  (:require
   [ligaspace.panels.common :refer [panel-template panels]]))


(defn profile-panel []
  [panel-template
   (fn []
     [:div
      [:h1 "Profile"]
      [:h1 "Profile"]
      [:h1 "Profile"]])])
(defmethod panels :profile-panel [] [profile-panel])