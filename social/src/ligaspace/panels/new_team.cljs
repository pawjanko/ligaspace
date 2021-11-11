(ns ligaspace.panels.new-team
  (:require
   [ligaspace.panels.common :refer [panels]]
   [ligaspace.components.common :refer [top-bar-wrapper title-container-wrapper]]
   [ligaspace.panels.teams :refer [teams-bread-crumbs]]
   [fork.re-frame :as fork]
   [re-frame.core :as re-frame]
   [ligaspace.state.common.teams.events :as teams-events]
   [ligaspace.components.forms :as forms]
   [ligaspace.components.messages :refer [error-message]]
   [ligaspace.state.common.navigation.events :as nav-events]
   [ligaspace.common.styles :as styles]))



(def bread-crumbs-config (conj teams-bread-crumbs
                               {:name "Stwórz drużynę"}))


(defn new-team-form []
  [forms/form
   :new-team-form
   #(re-frame/dispatch [::teams-events/create-team %])
   (fn [fork-data]
     [:div
      (when (get (:on-submit-server-message fork-data) :ls-request-error)
        [error-message
         "Nie udało się stworzyć drużyny"
         "Prosimy odświerzyć stornę, lub spróbować później."])
      [forms/text-input {:name        :team-name
                         :label       "Nazwa drużyny"
                         :placeholder "Nazwa Drużyny"
                         :type        "text"} fork-data]
      [forms/prefixed-text-input {:name         :team-handle
                                  :prefix-input "~"
                                  :label        "Uchwyt drużyny"
                                  :placeholder  "nazwa-drużyny"
                                  :type         "text"} fork-data]
      [:button.ui.button.secondary {:type "button"
                                    :style    styles/margin-top-30
                                    :disabled (:submitting? fork-data)
                                    :on-click #(re-frame/dispatch [::nav-events/navigate [:teams]])}
       "Anuluj"]

      [:button.ui.button.primary {:type     "submit"
                                  :style    styles/margin-top-30
                                  :class    (when (:submitting? fork-data) "loading")
                                  :disabled (:submitting? fork-data)} [:i.plus.icon]
       "Stwórz drużynę"]])])


(defn new-team-panel []
  [top-bar-wrapper
   [title-container-wrapper {:bread-crumbs-config bread-crumbs-config
                             :title-icon :i.plus.icon
                             :title "Stwórz drużynę"}
    [new-team-form]]])
(defmethod panels :new-team-panel [] [new-team-panel])

