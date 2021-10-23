(ns ligaspace.components.forms
  (:require [fork.re-frame :as fork]))


(def input-styling {:style {:margin-top 20 :margin-bottom 20}})


(defn text-input [{:keys [name label type placeholder]}
                  {:keys [values
                          handle-change
                          normalize-name
                          handle-blur
                          submitting?]}]
  [:div input-styling
   [:h5 label]
   [:div.ui.input
    {:style {:width 330}}
    [:input {:name        (normalize-name name)
             :placeholder placeholder
             :disabled    submitting?
             :type        type
             :value       (values name)
             :on-change   handle-change
             :on-blur     handle-blur}]]])


(defn prefixed-text-input [{:keys [name prefix-input label placeholder type]}
                           {:keys [values
                                   handle-change
                                   server-errors
                                   normalize-name
                                   touched
                                   on-submit-server-message
                                   handle-blur
                                   submitting?]}]  
  [:div input-styling
   [:h5 label]
   #_(when (touched name))
   #_[:p (touched name)]
   [:p (get (get on-submit-server-message name) 0)]
   #_[:p (get (get server-errors name) 1)]
   [:div.ui.labeled.input
    [:div.ui.label prefix-input]
    [:input {:name        (normalize-name name)
             :placeholder placeholder
             :disabled    submitting?
             :type        type
             :value       (values name)
             :on-change   handle-change
             :on-blur     handle-blur}]]])


(defn form [form-id form-on-submit body-fn]
  [fork/form {:form-id           form-id
              :path              [:form form-id]
              :validation nil
              :prevent-default?  true
              :clean-on-unmount? true
              :keywordize-keys   true
              :on-submit         form-on-submit}
   (fn [fork-data]
     [:form
      {:id        form-id
       :on-submit (:handle-submit fork-data)}
      [body-fn fork-data]])])
