(ns ligaspace.panels.user
  (:require
   [ligaspace.panels.common :refer [panels]]
   [ligaspace.components.common :refer [top-bar-wrapper loader-centered]]
   [ligaspace.state.common.teams.subs :as teams-subs]
   [ligaspace.state.common.user.subs :as users-subs]
   [re-frame.core :as re-frame]
   [ligaspace.components.messages :refer [error-message warning-message]]
   [ligaspace.common.styles :as styles]
   [ligaspace.common.defaults :as defaults]))

(defn panel-error-message
  []
  (let [fetch-user-not-found? (re-frame/subscribe [::teams-subs/not-found? :fetch-user])
        fetch-user-failure? (re-frame/subscribe [::teams-subs/failure? :fetch-user])] ;; TODO to change when extracted
    (fn []
      (cond
        @fetch-user-failure? [error-message
                              "Nie udało się pobrać informacji o użytkowniku"
                              "Prosimy odświerzyć stornę, by spróbować ponownie"]
        @fetch-user-not-found? [warning-message
                                "Użytkownik nie istnieje"]))))

(defn panel-content
  []
  (let [user (re-frame/subscribe [::users-subs/user-profile])
        fetch-user-loading? (re-frame/subscribe [::teams-subs/loading? :fetch-user])]
    (if @fetch-user-loading?
      [loader-centered]
      (when @user ; TODO could be do better
        [:div
         [:h1.ui.horizontal.divider
          [:img.rounded.image {:style styles/max-width-150
                               :src (or defaults/profile-logo-url-black (:profile-picture-url @user))}]]
         [:div.ui.center.aligned.container
          {:style styles/margin-top-60}
          [:h1 (str (:first-name @user) " " (:last-name @user))]
          [:h3 (str "@" (:username @user))]]]))))

(defn user-panel []
  [top-bar-wrapper
   [:div.ui.stackable.one.column.grid.container>div.column
    [panel-error-message]
    [panel-content]]])
(defmethod panels :user-panel [] [user-panel])