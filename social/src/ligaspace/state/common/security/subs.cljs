(ns ligaspace.state.common.security.subs 
  (:require [re-frame.core :as re-frame]))

(re-frame/reg-sub
 ::user-info
 (fn [db _]
   (:user-info db)))