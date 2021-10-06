(ns ligaspace.state.common.teams.subs 
  (:require [re-frame.core :as re-frame]))


(re-frame/reg-sub
 ::items?
 (fn [db]
   (:items? (:teams db))))


(re-frame/reg-sub ;; TODO probably  ::teams can be used here
 ::is-loading
 (fn [db]
   (:loading (:teams db))))