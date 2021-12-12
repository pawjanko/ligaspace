(ns ligaspace.state.common.events
  (:require
   [re-frame.core :as re-frame]
   [ligaspace.state.common.db :as db]))


(re-frame/reg-event-fx
 ::initialize-db
 (fn [_ [_ _]]
   {:db db/default-db}))



(re-frame/reg-event-fx
 ::initialize-db
 (fn [_ [_ _]]
   {:db db/default-db}))


(re-frame/reg-fx
 :show-toast
 (fn [[type message]]
   (.toast (js/$ (js/jQuery "body"))
           (clj->js {:class   type
                     :message message
                     :displayTime 1800}))))