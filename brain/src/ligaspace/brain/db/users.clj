(ns ligaspace.brain.db.users
  (:require
   [taoensso.timbre :as timbre :refer [info]]
   [ligaspace.brain.db.common :as db]))

(defn fetch-user [id]
  (db/query :users/fetch {:id id}))

(defn create-user [user]
  (info (str "Creating user: " (:id user)))
  (db/insert :users user))

(defn update-email-verified [user-id is-email-verified last-change]
  (info (str "Email verified for: " user-id))
  (db/update :users {:email_verified is-email-verified
                     :last_change    last-change}
             :users/where {:id user-id}))
