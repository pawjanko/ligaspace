(ns ligaspace.state.common.link.subs
  (:require
   [re-frame.core :as re-frame]))


(re-frame/reg-sub
 ::link-info
 (fn [db]
   (get-in db [:entities :link-info])))