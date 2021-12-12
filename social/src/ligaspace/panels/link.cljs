(ns ligaspace.panels.link
  (:require
   [ligaspace.panels.common :refer [panels]]
   [ligaspace.components.common :refer [top-bar-wrapper]]
   [ligaspace.components.messages :refer [error-message warning-message]]
   [ligaspace.state.common.teams.subs :as teams-subs]
   [ligaspace.state.common.link.subs :as links-subs]
   [ligaspace.state.common.link.events :as links-events]
   [ligaspace.common.styles :as styles]
   [re-frame.core :as re-frame]))

; TODO where is spinner ???


(defn panel-error-message
  []
  (let [fetch-link-info-failure? (re-frame/subscribe [::teams-subs/failure? :fetch-link-info])
        fetch-link-info-not-found? (re-frame/subscribe [::teams-subs/not-found? :fetch-link-info])
        join-team-failure? (re-frame/subscribe [::teams-subs/failure? :join-team])] ;; TODO to change when extracted
    (fn []
      (cond
        @fetch-link-info-failure? [error-message
                                   "Nie udało się pobrać informacji o linku"
                                   "Prosimy odświerzyć stornę, by spróbować ponownie"]
        @join-team-failure? [error-message
                                   "Nie udało się dołączyć do drużyny"
                                   "Prosimy odświerzyć stornę, by spróbować ponownie"]
        @fetch-link-info-not-found? [warning-message
                                     "Link wygasł, bądź nie instnieje"
                                     "Poproś kapitana drużyny o wygenerowanie nowego linku."]))))


(defn panel-content
  []
  (let [link-info (re-frame/subscribe [::links-subs/link-info])
        join-team-loading? (re-frame/subscribe [::teams-subs/loading? :join-team])]
    (when @link-info
      [:div.ui.one.column.centered.grid>div.column {:style {:max-width 500}}
       [:div.ui.fluid.card
        [:div.content
         [:div.header {:style styles/padding-bottom-30} "Czy chcesz dołączyć do drużyny?"]
         [:div.header.center.aligned.author {:style styles/padding-bottom-10}
          [:a.ui.header.blue {:href (str "/teams/" (:team-handle @link-info))
                              :target "_blank"
                              :rel "noopener noreferrer"} (:team-name @link-info)]]]
        [:div.extra.content
         [:div.ui.two.buttons
          [:div.ui.basic.red.button
           {:on-click #(.back js/history)} "Anuluj"]
          [:div.ui.basic.green.button {:class (when @join-team-loading? "loading")
                                       :on-click #(re-frame/dispatch [::links-events/join-team])}
           "Dołącz"]]]]])))


(defn link-panel []
  [top-bar-wrapper
   [:div.ui.stackable.one.column.grid.container>div.column
    [panel-error-message]
    [panel-content]]])
(defmethod panels :link-panel [] [link-panel])
