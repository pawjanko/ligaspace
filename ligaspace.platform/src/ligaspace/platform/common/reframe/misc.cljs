(ns ligaspace.platform.common.reframe.misc
  (:require [re-frame.core :as re-frame]))

(re-frame/reg-fx
 :misc/dispatch-events ; TODO should it be effect?
 (fn [[events-to-dispatch]]
   (doall (map #(re-frame/dispatch %) events-to-dispatch))))