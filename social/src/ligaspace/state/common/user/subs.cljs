(ns ligaspace.state.common.user.subs
  (:require
   [re-frame.core :as re-frame]))


(re-frame/reg-sub
 ::user-profile
 (fn [db]
   (get-in db [:entities :user-profile])))