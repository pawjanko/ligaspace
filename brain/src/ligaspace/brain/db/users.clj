(ns ligaspace.brain.db.users
  (:require
   [taoensso.timbre :as timbre :refer [info]]
   [ligaspace.brain.db.sql :as sql]
   [ligaspace.brain.db.common :as db-common]))

; TODO refactor (what params needed)

(defn fetch-user [id]
  (sql/user-get-by-id db-common/datasource {:id id}))


(defn fetch-user-username [username]
  (sql/user-get-by-username db-common/datasource {:username username}))


(defn create-user [user]
  (info (str "Creating user: " (:id user)))
  (sql/user-save-user db-common/datasource user))


(defn update-email-verified [user-id is-email-verified last-change]
  (info (str "Email verified for: " user-id))
  (sql/user-update-email-verified db-common/datasource {:id             user-id
                                                        :email-verified is-email-verified
                                                        :last-change    last-change}))
