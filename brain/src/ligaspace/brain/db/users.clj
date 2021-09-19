(ns ligaspace.brain.db.users
  (:require [oksql.core :as oksql]
            [taoensso.timbre :as timbre :refer [error info]])
  (:refer-clojure :exclude [update]))


(def db {:connection-uri "jdbc:postgresql://localhost:5432/ligaspace"
         :user "postgres"
         :password "postgres"}) ; TODO hide cres + hikari things



(defn -query [& args]
  (try (apply oksql/query (cons db args))
       (catch Exception e (let [message (.getMessage e)]
                            (error message))))) ; TODO what about alerting & customizing message e.g. users were queried or teams


(defn -insert [& args]
  (try (apply oksql/insert (cons db args))
       (catch Exception e (let [message (.getMessage e)]
                            (error message))))) ; TODO what about alerting & customizing message e.g. users were queried or teams

(defn -update [& args]
  (try (apply oksql/update (cons db args))
       (catch Exception e (let [message (.getMessage e)]
                            (error message))))) ; TODO what about alerting & customizing message e.g. users were queried or teams


(defn fetch-user [id]
  (-query :users/fetch {:id id}))


(defn create-user [user]
  (info (str "Creating user: " (:id user)))
  (-insert :users user))

(defn update-email-verified [user-id is-email-verified last_change]
  (info (str "Email verified for: " user-id))
  (-update :users {:email_verified is-email-verified
                   :last_change last_change}
           :users/where {:id user-id}))
