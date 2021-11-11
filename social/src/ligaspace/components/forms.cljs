(ns ligaspace.components.forms
  (:require [fork.re-frame :as fork]
            [ligaspace.state.common.teams.events :as teams-events]
            [re-frame.core :as re-frame]
            [ligaspace.common.styles :as styles]))


(def input-styling {:style (merge styles/margin-top-30 styles/margin-bottom-30)})


(defn input-error-label
  [error-msg]
  [:div.ui.red.basic.label {:style (merge styles/margin-top-10 styles/margin-bottom-10)} error-msg])


(defn text-input [{:keys [name label type placeholder]}
                  {:keys [values
                          handle-change
                          normalize-name
                          path
                          on-submit-server-message
                          handle-blur
                          submitting?]}]
  (let [errors (get on-submit-server-message name)
        errors? (not (= (count errors) 0))]
    [:div input-styling
     [:h5 label]
     [:div.field
      [:div.ui.input (merge {:style styles/width-300} (when errors? {:class "error"}))
       [:input {:name        (normalize-name name)
                :placeholder placeholder
                :disabled    submitting?
                :type        type
                :value       (values name)
                :on-change   handle-change
                :on-blur     handle-blur
                :on-click    #(re-frame/dispatch [::teams-events/remove-input-error-msg path name])}]]]
     (when errors?
       [input-error-label (get errors 0)])]))


(defn prefixed-text-input [{:keys [name prefix-input label placeholder type]}
                           {:keys [values
                                   handle-change
                                   normalize-name
                                   path
                                   on-submit-server-message
                                   handle-blur
                                   submitting?]}]
  (let [errors (get on-submit-server-message name)
        errors? (not (= (count errors) 0))]
    [:div input-styling
     [:h5 label]
     [:div.field
      [:div.ui.labeled.input (when errors? {:class "error"})
       [:div.ui.label prefix-input]
       [:input {:name        (normalize-name name)
                :placeholder placeholder
                :disabled    submitting?
                :type        type
                :value       (values name)
                :on-change   handle-change
                :on-blur     handle-blur
                :on-click    #(re-frame/dispatch [::teams-events/remove-input-error-msg path name])}]]]
     (when errors?
       [input-error-label (get errors 0)])]))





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
