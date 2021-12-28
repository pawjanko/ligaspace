(ns ligaspace.panels.team
  (:require
   [ligaspace.panels.common :refer [panels]]
   [ligaspace.components.common :refer [top-bar-wrapper  loader-centered loader-left]]
   [re-frame.core :as re-frame]
   [ligaspace.state.common.teams.events :as teams-events]
   [ligaspace.common.styles :as styles]
   [ligaspace.state.common.teams.subs :as teams-subs]
   [ligaspace.state.common.navigation.events :as nav-events]
   [ligaspace.components.messages :refer [error-message]]
   [reagent.core :as reagent]
   [reagent.dom :as rdom]
   [ligaspace.routes :refer [url-for]]
   [ligaspace.common.defaults :as defaults]))


(defn team-invite []
  (reagent/create-class
   {:component-did-mount
    (fn [this] (.accordion (js/$ (rdom/dom-node this))))
    :reagent-render
    (fn []
      (let [active? (re-frame/subscribe [::teams-subs/team-invite-active?])
            loading? (re-frame/subscribe [::teams-subs/loading? :generate-team-invite-link])
            failure? (re-frame/subscribe [::teams-subs/failure? :generate-team-invite-link])
            team-invite-link (re-frame/subscribe [::teams-subs/team-invite-link])
            button-enabled? (re-frame/subscribe [::teams-subs/active? :team-invite-button])]
        [:div.ui.styled.fluid.accordion
         {:style styles/margin-bottom-60}
         [:div.title
          {:on-click #(re-frame/dispatch [::teams-events/team-invite-active-toggle])}
          [:i.dropdown.icon] "Dodaj zawodnika"]
         [:div.content {:class (when @active? [:active])}
          (cond @loading? [loader-centered]
                @failure? [error-message
                           "Nie udało się wygenerować linka"
                           "Prosimy odświerzyć stornę i spróbować ponownie"]
                :else [:div [:p {:style styles/margin-bottom-30} "Został dla Ciebie wygenerowany link wielokrotnego użytku, który będzie ważny 3h. Możesz przesłać go bezpiecznym kanałem osobom, które mają dołączyć do Twojego zespołu."]
                       [:div.ui.fluid.input
                        [:input {:value @team-invite-link
                                 :on-change (fn [_] @team-invite-link)
                                 :type  "text"}]
                        [:button.ui.teal.right.labeled.icon.button
                         {:class    [(when (not @button-enabled?) "disabled")]
                          :on-click #(re-frame/dispatch [::teams-events/copy-team-invite-link-to-clipboard @team-invite-link])}
                         [:i.copy.icon]
                         (if @button-enabled?
                           "Do schowka"
                           "Skopiowano!")]]])]]))}))


(defn team-info [team fetching-team?] ; TODO maybe team should be splited to values only used
  (let [logo-url (:logo-url team)]
    [:div
     [:img.ui.small.rounded.image
      (if logo-url
        {:src logo-url}
        {:style styles/padding-30
         :src   defaults/team-logo-url-black})]
     [:div {:style styles/margin-top-30}
      (when (and (nil? team)
                 fetching-team?)
        [loader-left])]
     [:h1 (:name team)]
     [:h3 (:handle team)]]))


(defn image
  [img-placeholder img-url] ; TODO it should show placeholder while image is being downloaded from cdn
  [:img.ui.avatar.image {:src     img-url
                         :on-load (fn [_] (comment))}])

(defn team-member
  [team-member leader?]
  [:div.item {:style styles/margin-bottom-10
            :on-click #(re-frame/dispatch [::nav-events/navigate [:user :username (:username team-member)]])}
   (when leader? [:div.right.floated.content [:div.ui.primary.label {:title "Kapitan"}
                                              [:i.ring.icon] "K"]])
   [image nil (or (:profile-picture-url team-member) defaults/profile-logo-url-black)]
   [:div.content [:a.header (str (:first-name team-member) " " (:last-name team-member))]]])


(defn team-members
  [team-members leader-username loading?]
  [:div #_{:style styles/margin-top-60}
   [:h1 {:style styles/margin-bottom-30} "Zawodnicy"]
   (when (and (nil? team-members)
              loading?) [loader-centered])
   [:div.ui.middle.aligned.big.list
    (for [member team-members] ^{:key (:username member)}
         (if (= (:username member) leader-username)
           [team-member member true]
           [team-member member false]))]])


(defn panel-content
  []
  (let [team (re-frame/subscribe [::teams-subs/team])
        fetching-team? (re-frame/subscribe [::teams-subs/fetching-single-team?])
        team-invite-visible? (re-frame/subscribe [::teams-subs/team-invite-visible?])]
    (fn []
      [:div.ui.stackable.two.column.grid.container
       [:div.column [team-info @team @fetching-team?]]
       [:div.column [:div
                     (when @team-invite-visible? [team-invite])
                     [team-members (:members @team) (:leader-username @team) @fetching-team?]]]])))


(defn panel-error-message
  []
  (let [fetch-single-team-failure? (re-frame/subscribe [::teams-subs/fetch-single-team-failure?])]
    (fn []
      (when @fetch-single-team-failure?
        [error-message
         "Nie udało się pobrać informacji o drużynie"
         "Prosimy odświerzyć stornę, by spróbować ponownie"]))))

(defn team-panel []
  [top-bar-wrapper
   [:div.ui.stackable.one.column.grid.container>div.column
    [panel-error-message]
    [panel-content]]])

(defmethod panels :team-panel [] [team-panel])