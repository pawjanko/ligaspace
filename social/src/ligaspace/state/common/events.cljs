(ns ligaspace.state.common.events
  (:require
   [re-frame.core :as re-frame]
   [ligaspace.state.common.db :as db]))


(re-frame/reg-event-fx
 ::initialize-db
 (fn [_ [_ _]]
   {:db db/default-db}))

