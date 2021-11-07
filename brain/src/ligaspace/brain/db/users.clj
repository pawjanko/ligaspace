(ns ligaspace.brain.db.users
  (:require
   [taoensso.timbre :as timbre :refer [info]]
   [hugsql.core :as hugsql]
   [ligaspace.brain.db.common :as db-common]))


; TODO please refactor as it is in teams.clj
(hugsql/def-db-fns "ligaspace/brain/db/sql/users.sql")


(defn fetch-user [id]
  (sql-get-by-id db-common/datasource {:id id}))


(defn create-user [user]
  (info (str "Creating user: " (:id user)))
  (sql-save-user db-common/datasource user))


(defn update-email-verified [user-id is-email-verified last-change]
  (info (str "Email verified for: " user-id))
  (sql-update-email-verified db-common/datasource {:id             user-id
                                                   :email-verified is-email-verified
                                                   :last-change    last-change}))
