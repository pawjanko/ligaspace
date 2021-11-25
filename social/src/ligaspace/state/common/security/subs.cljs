(ns ligaspace.state.common.security.subs 
  (:require [re-frame.core :as re-frame]))

(re-frame/reg-sub
 ::user-info
 (fn [db _]
   (:user-info db)))

(re-frame/reg-sub
 ::username
 (fn [db _]
   (get-in db [:user-info :username])))