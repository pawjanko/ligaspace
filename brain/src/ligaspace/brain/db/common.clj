(ns ligaspace.brain.db.common
  (:require
   [hikari-cp.core :as cp]
   [mount.core :as mount]
    [pg-types.all]
   [camel-snake-kebab.core :as csk]))


(def -db-params {:username      "postgres"
                 :password      "postgres"
                 :port-number   5432
                 :database-name "ligaspace"
                 :server-name   "localhost"})


(mount/defstate datasource
  :start (let [params     (merge -db-params {:auto-commit        true
                                             :read-only          false
                                             :adapter            "postgresql"
                                             :connection-timeout 30000
                                             :validation-timeout 5000
                                             :idle-timeout       600000
                                             :max-lifetime       1800000
                                             :minimum-idle       10
                                             :maximum-pool-size  10
                                             :pool-name          "db-pool"
                                             :register-mbeans    false})
               datasource (cp/make-datasource params)]
           {:datasource  datasource
            :identifiers csk/->kebab-case})
  :stop (cp/close-datasource (:datasource datasource)))
