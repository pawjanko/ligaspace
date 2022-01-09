(ns ligaspace.platform.common.reframe.router
  (:require [re-frame.core :as re-frame]
            [ligaspace.platform.routes :refer [navigate!]]))

(re-frame/reg-sub
 :router/active-panel
 (fn [db _]
   (:active-panel db)))

(re-frame/reg-event-fx
 :router/set-active-panel
 (fn [{:keys [db]} [_ active-panel]]
   {:db (assoc db :active-panel active-panel)}))

(re-frame/reg-event-fx
 :router/navigate
 (fn [_ [_ handler]]
   {:router/navigate! handler}))

(re-frame/reg-fx
 :router/navigate!
 (fn [handler]
   (navigate! handler)))