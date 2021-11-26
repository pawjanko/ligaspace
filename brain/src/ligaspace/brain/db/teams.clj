(ns ligaspace.brain.db.teams
  (:require
   [taoensso.timbre :as timbre :refer [info]]
   [ligaspace.brain.db.common :as db-common]
   [tick.alpha.api :as t]
   [ligaspace.brain.db.hugsql.sql-teams :as sql]
   #_[pg-types.all]
   [clojure.java.jdbc :as jdbc]
   [cheshire.core :as json]))



(defn create-team [{:keys [handle name leader logo_url] :as team}]
  (let [team-id (java.util.UUID/randomUUID)
        team-to-create
        (-> team
            (assoc :last-change (java.sql.Timestamp/from (t/now)))
            (assoc :id team-id))]
    (info (str "Creating team: " team-id))
    (jdbc/with-db-transaction [tx db-common/datasource]
      (sql/sql-save-team tx team-to-create)
      (sql/sql-add-user-to-team tx {:user-id leader
                                    :team-id team-id}))))

(defn handle-exists? [handle]
  (let [count (:count (sql/sql-count-by-handle db-common/datasource {:handle handle}))]
    (if (= count 1) true false)))

(defn get-teams-of-the-user [user-id]
  (map (fn [result-entry]
         {:name     (:name result-entry)
          :handle   (:handle result-entry)
          :logo-url (:logo-url result-entry)})
       (sql/sql-get-teams-of-user db-common/datasource {:user-id (java.util.UUID/fromString user-id)})))


(defn get-single-team [handle]  
  (let [db-result (sql/sql-get-single-team-by-handle db-common/datasource {:handle handle})
        leader-entry (first
                      (filter #(= (:leader db-result) (java.util.UUID/fromString (:user-id %)))
                              (:members db-result)))
        leader-username (:username leader-entry)
        members-without-user-id (map #(dissoc % :user-id) (:members db-result))]

    (-> db-result
        (assoc :members members-without-user-id)
        (assoc :leader-username leader-username)
        (dissoc :leader))))
