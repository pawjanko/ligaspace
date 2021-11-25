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
  (let [result (sql/sql-get-single-team-by-handle db-common/datasource {:handle handle})
        leader-entry (first
                      (filter #(= (:leader result) (java.util.UUID/fromString (:user-id %)))
                              (:members result)))
        leader-username (:username leader-entry)]

    (-> result
        (assoc :leader-username leader-username)
        (dissoc :leader))))

#_(get-single-team "legia")


#_{:handle          "legia"
   :name            "Legia Warszawa"
   :logo-url        "http://localhost:5000/static/legia2.png"
   :leader-username "0773805b60-262f65@inbox.mailtrap.io"
   :members         [{:username            "0773805b60-262f65@inbox.mailtrap.io"
                      :first-name          "Paweł"
                      :last-name           "Nowak"
                      :profile-picture-url "http://localhost:5000/static/profile.webp"}]}


#_(json/parse-string (get-single-team "foo"))


#_(get-teams-of-the-user (java.util.UUID/fromString "ba0f88dd-0634-44b2-912e-fad561d0a623"))