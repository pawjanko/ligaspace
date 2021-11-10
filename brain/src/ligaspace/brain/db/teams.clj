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

(defn get-teams-of-the-user [user-id]
  (map (fn [result-entry]
         {:name (:name result-entry)
          :handle (:handle result-entry)
          :logo-url (:logo-url result-entry)
          :leader {:first-name (:user-first-name result-entry)
                   :last-name (:user-last-name result-entry)
                   :username (:user-username result-entry)}}) 
       (sql-get-teams-of-user db-common/datasource {:user-id (java.util.UUID/fromString user-id)})))


#_(get-teams-of-the-user (java.util.UUID/fromString "ba0f88dd-0634-44b2-912e-fad561d0a623"))