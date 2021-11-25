(ns ligaspace.state.common.teams.subs
  (:require 
   [re-frame.core :as re-frame]
            [ligaspace.state.common.security.subs :as security-subs]))


(re-frame/reg-sub
 ::teams
 (fn [db]
   (vals (get-in db [:entities :teams]))))


(re-frame/reg-sub ;; TODO probably  ::teams can be used here
 ::fetching-teams?
 (fn [db]
   (:fetch-teams (:loading db))))


(re-frame/reg-sub ;; TODO probably  ::teams can be used here
 ::fetch-teams-failure?
 (fn [db]
   (:fetch-teams (:failure db))))


(re-frame/reg-sub ;; TODO probably  ::teams can be used here
 ::fetch-single-team-failure?
 (fn [db]
   (:fetch-single-team (:failure db))))


(re-frame/reg-sub
 ::team
 (fn [db]
   (let [team-handle (get-in db [:references :team-panel-team-handle])]
     (get-in db [:entities :teams team-handle]))))


(re-frame/reg-sub ;; TODO probably  ::teams can be used here
 ::fetching-single-team?
 (fn [db]
   (get-in db [:loading :fetch-single-team])))


(re-frame/reg-sub 
 ::add-player-widget-active?
 (fn [db]
   (get-in [:active :add-player-widget] db)))


(re-frame/reg-sub
 ::add-player-widget-visible?
 (fn [_]
   [(re-frame/subscribe [::team])
    (re-frame/subscribe [::security-subs/username])])
 (fn [[current-team username]]
   (and (and (not (nil? current-team)) (not (nil? username)))
        (= (:leader-username current-team) username))))