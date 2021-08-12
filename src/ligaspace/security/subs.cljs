(ns ligaspace.security.subs)

(re-frame/reg-sub
 ::user-info
 (fn [db _]
   (:user-info db)))