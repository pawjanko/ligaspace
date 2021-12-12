(ns ligaspace.state.common.teams.events
  (:require [re-frame.core :as re-frame]
            [re-frame.clipboard-fx :as clipboard-fx]
            [ligaspace.state.common.utils :refer [xhr-default]]
            [fork.re-frame :as fork]))


(re-frame/reg-event-fx
 ::fetch-teams
 (fn [{:keys [db]} [_ _]]
   {:http-xhrio (xhr-default db
                             {:method          :get
                              :suffix-uri  "teams"
                              :on-success      [::fetch-teams-success]
                              :on-failure      [::fetch-teams-failure]})
    :db (-> db
            (assoc-in [:entities :teams] [])
            (assoc-in [:failure :fetch-teams] false)
            (assoc-in [:loading :fetch-teams] true))}))


(re-frame/reg-event-fx
 ::create-team
 (fn [{db :db} [_ {:keys [values path]}]]
   {:db (fork/set-submitting db path true)
    :http-xhrio (xhr-default db
                             {:method          :post
                              :suffix-uri      "teams"
                              :params values
                              :on-success      [::create-team-success path (:team-handle values)]
                              :on-failure      [::create-team-failure path]})}))


(re-frame/reg-event-fx
 ::fetch-single-team
 (fn [{:keys [db]} [_ team-handle]]
   {:http-xhrio (xhr-default db
                             {:method          :get
                              :suffix-uri (str "teams/" team-handle)
                              :on-success      [::fetch-single-team-success]
                              :on-failure      [::fetch-single-team-failure]})
    :db (-> db
            (assoc-in [:failure :fetch-single-team] false)
            (assoc-in [:loading :fetch-single-team] true))}))


(re-frame/reg-event-fx
 ::generate-team-invite-link
 (fn [{:keys [db]} [_ _]]
   (let [team-handle (get-in db [:references :team-panel-team-handle])]
     {:http-xhrio (xhr-default db
                              {:method          :post
                               :suffix-uri (str "links/team-invites/" team-handle)
                               :on-success      [::generate-team-invite-link-success]
                               :on-failure      [::generate-team-invite-link-failure]})
     :db (-> db
             (assoc-in [:failure :generate-team-invite-link] false)
             (assoc-in [:loading :generate-team-invite-link] true))})))


(re-frame/reg-event-db
 ::generate-team-invite-link-success
 (fn [db [_ result]]
   (println (:link result))
   (-> db
       (assoc-in [:entities :team-invite-link] (:link result))
       (assoc-in [:failure :generate-team-invite-link] false)
       (assoc-in [:loading :generate-team-invite-link] false))))


(re-frame/reg-event-db
 ::generate-team-invite-link-failure
 (fn [db [_ _]]
   (-> db
       (assoc-in [:failure :generate-team-invite-link] true)
       (assoc-in [:loading :generate-team-invite-link] false))))


(re-frame/reg-event-db
 ::fetch-teams-success
 (fn [db [_ result]]
   (-> db
       (update-in [:entities :teams] (fn [teams]
                                       (reduce
                                        (fn [m team]
                                          (assoc m (:handle team) team)) {} result)))
       (assoc-in [:failure :fetch-teams] false)
       (assoc-in [:loading :fetch-teams] false))))


(re-frame/reg-event-db
 ::fetch-teams-failure
 (fn [db [_ _]]
   (-> db
       (assoc-in [:failure :fetch-teams] true)
       (assoc-in [:loading :fetch-teams] false))))


(re-frame/reg-event-db
 ::set-team-panel-team
 (fn [db [_ team-handle]]
   (-> db
       (assoc-in [:references :team-panel-team-handle] team-handle))))


(re-frame/reg-event-fx
 ::create-team-success
 (fn [{db :db} [_ path new-team-handle]]
   {:db (-> db
            (fork/set-submitting path false))
    :fx [[:navigate [:team :team-handle new-team-handle]]
         [:show-toast ["success" "Pomyślnie utworzono drużynę!"]]]}))


(re-frame/reg-event-fx
 ::create-team-failure
 (fn [{db :db} [_ path result]]
   (let [validation-errors-resp (get-in result [:response :humanized])
         server-message         (if validation-errors-resp validation-errors-resp {:ls-request-error "foo"})]
     {:db (-> db
              (fork/set-submitting path false)
              (fork/set-server-message path server-message))})))


(re-frame/reg-event-fx
 ::remove-input-error-msg
 (fn [{db :db} [_ path input-name]]
   {:db (-> db
            (update-in (conj path :server-message) dissoc input-name))}))


(re-frame/reg-event-fx
 ::team-invite-active-toggle
 (fn [{db :db} [_ _]]
   {:db (-> db
            (update-in [:active :team-invite] (fn [x] (not x)))
            (assoc-in [:active :team-invite-button] true))
    :fx [[:dispatch [::generate-team-invite-link]]]}))


(re-frame/reg-event-fx
 ::copy-team-invite-link-to-clipboard
 (fn [_ [_ link]]
   {::clipboard-fx/copy {:text       link
                         :on-success [::copy-team-invite-link-to-clipboard-success]
                         :on-failure [::copy-team-invite-link-to-clipboard-failure]}}))


(re-frame/reg-event-db
 ::copy-team-invite-link-to-clipboard-success
 (fn [db [_ _]]
   (-> db
       (assoc-in [:active :team-invite-button] false))))


(re-frame/reg-event-db
 ::copy-team-invite-link-to-clipboard-failure
 (fn [db [_ _]]
   db))

(re-frame/reg-event-db
 ::fetch-single-team-success
 (fn [db [_ result]]
   (-> db
       (assoc-in [:entities :teams] {(:handle result) nil})
       (assoc-in [:entities :teams (:handle result)] result)
       (assoc-in [:failure :fetch-single-team] false)
       (assoc-in [:loading :fetch-single-team] false))))


(re-frame/reg-event-db
 ::fetch-single-team-failure
 (fn [db [_ _]]
   (-> db
       (assoc-in [:failure :fetch-single-team] true)
       (assoc-in [:loading :fetch-single-team] false))))


(re-frame/reg-event-fx
 ::fetch-team-invite-link
 (fn [{:keys [db]} [_ team-handle]]
   {:http-xhrio (xhr-default db
                             {:method          :get
                              :suffix-uri      (str "links/team-invite/" team-handle)
                              :on-success      [::fetch-team-invite-link-success]
                              :on-failure      [::fetch-team-invite-link-failure]})
    :db (-> db
            (assoc-in [:entities :links :team-invite :link] nil)
            (assoc-in [:failure :team-invite] false)
            (assoc-in [:loading :team-invite] true))}))

