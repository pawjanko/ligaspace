(ns ligaspace.brain.middleware
  (:require
   [ring.middleware.reload :refer [wrap-reload]]
   [ring.middleware.defaults :refer [api-defaults wrap-defaults]]))


(def middleware ; should be per env
  [#(wrap-defaults % api-defaults)
   wrap-reload])
