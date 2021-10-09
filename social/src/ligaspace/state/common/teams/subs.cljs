(ns ligaspace.state.common.teams.subs
  (:require [re-frame.core :as re-frame]))


(re-frame/reg-sub
 ::items
 (fn [db]
   (:teams (:entities db))))


(re-frame/reg-sub ;; TODO probably  ::teams can be used here
 ::is-loading
 (fn [db]
   (:teams-panel (:loading db))))


(re-frame/reg-sub ;; TODO probably  ::teams can be used here
 ::is-teams-fetch-fail
 (fn [db]
   (:teams-panel (:failure db))))