(ns ligaspace.brain.db.common
  (:require
   [taoensso.timbre :as timbre :refer [error]]
   [oksql.core :as oksql]
   [ligaspace.brain.db.config :as db-config])
  (:refer-clojure :exclude [update]))


(defn query [& args]
  (try (apply oksql/query (cons db-config/db-datasource args))
       (catch Exception e (error e)))) ; TODO what about alerting & customizing message e.g. users were queried or teams


(defn insert [& args]
  (try (apply oksql/insert (cons db-config/db-datasource args))
       (catch Exception e (error e)))) ; TODO what about alerting & customizing message e.g. users were queried or teams

(defn update [& args]
  (try (apply oksql/update (cons db-config/db-datasource args))
       (catch Exception e (error e)))) ; TODO what about alerting & customizing message e.g. users were queried or teams
