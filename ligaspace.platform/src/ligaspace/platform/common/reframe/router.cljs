(ns ligaspace.platform.common.reframe.router
  (:require [re-frame.core :as re-frame]
            [ligaspace.platform.routes :refer [navigate! set-router-effects]]))

(re-frame/reg-sub
 :router/active-panel
 (fn [db _]
   (:active-panel db)))

(re-frame/reg-event-fx
 :router/set-active-panel
 (fn [{:keys [db]} [_ active-panel]]
   (let [route-entry (partial set-router-effects db active-panel)]
     (case active-panel
       :table (route-entry false [])
       :add-scores (route-entry false [])
       (route-entry)))))

(re-frame/reg-event-fx
 :router/navigate
 (fn [_ [_ handler]]
   {:router/navigate! handler}))

(re-frame/reg-fx
 :router/navigate!
 (fn [handler]
   (navigate! handler)))