(ns ligaspace.brain.db.teams
  (:require
   [taoensso.timbre :as timbre :refer [info]]
   [hugsql.core :as hugsql]
   [ligaspace.brain.db.common :as db-common]
   [tick.alpha.api :as t]))


(hugsql/def-db-fns "ligaspace/brain/db/sql/teams.sql")


(defn create-team [{:keys [handle name leader logo_url] :as team}]
  (let [team-id (java.util.UUID/randomUUID)
        team-to-create
        (-> team
            (assoc :last-change (java.sql.Timestamp/from (t/now)))
            (assoc :id team-id))]
    (info (str "Creating team: " team-id))
    (clojure.java.jdbc/with-db-transaction [tx db-common/datasource]
      (sql-save-team tx team-to-create)
      (sql-add-user-to-team tx {:user-id leader
                                :team-id team-id}))))

(defn handle-exists? [handle]
  (let [count (:count (sql-count-by-handle db-common/datasource {:handle handle}))]
    (if (= count 1) true false)))
