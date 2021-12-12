(ns ligaspace.brain.db.teams
  (:require
   [taoensso.timbre :as timbre :refer [info]]
   [ligaspace.brain.db.common :as db-common]
   [tick.alpha.api :as t]
   [ligaspace.brain.db.sql :as sql]
   #_[pg-types.all]
   [clojure.java.jdbc :as jdbc]
   [cheshire.core :as json]))


; TODO refactor (what params needed)

(defn create-team [{:keys [handle name leader logo_url] :as team}]
  (let [team-id (java.util.UUID/randomUUID)
        team-to-create
        (-> team
            (assoc :last-change (java.sql.Timestamp/from (t/now)))
            (assoc :id team-id))]
    (info (str "Creating team: " team-id))
    (jdbc/with-db-transaction [tx db-common/datasource]
      (sql/team-save-team tx team-to-create)
      (sql/team-add-user-to-team tx {:user-id leader
                                     :team-id team-id}))))

(defn handle-exists? [handle]
  (let [count (:count (sql/team-count-by-handle db-common/datasource {:handle handle}))]
    (if (= count 1) true false)))

(defn get-teams-of-the-user [user-id]
  (sql/team-get-teams-of-user db-common/datasource {:user-id (java.util.UUID/fromString user-id)}))


(defn get-single-team [handle]
  (let [db-result (sql/team-get-single-team-by-handle db-common/datasource {:handle handle})
        leader-entry (first
                      (filter #(= (:leader db-result) (java.util.UUID/fromString (:user-id %)))
                              (:members db-result)))
        leader-username (:username leader-entry)
        members-without-user-id (map #(dissoc % :user-id) (:members db-result))]
    (if (nil? db-result)
      db-result
      (-> db-result
          (assoc :members members-without-user-id)
          (assoc :leader-username leader-username)
          (dissoc :leader)))))


#_(defn add-user-to-team
    [user-id team-id]
    (sql/team-add-user-to-team db-common/datasource
                               {:user-id user-id
                                :team-id team-id}))