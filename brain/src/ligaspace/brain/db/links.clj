(ns ligaspace.brain.db.links
  (:require
   [taoensso.timbre :as timbre :refer [info]]
   [ligaspace.brain.db.sql :as sql]
   [ligaspace.brain.db.common :as db-common]
   [tick.alpha.api :as t]
   [clojure.string :as string]))


(defn create-team-invite [created-by team-handle duration-in-h]
  (info (str "Creating invite link for team-handle: " team-handle))
  (let [generated-hash           (string/replace (str (java.util.UUID/randomUUID)) #"-" "")
        duration-in-milliseconds (* duration-in-h 3600000)]
    (sql/link-save-link
     db-common/datasource
     (-> {}
         (assoc :hash generated-hash)
         (assoc :type "TEAM_INVITE")
         (assoc :created-at (java.sql.Timestamp/from (t/now)))
         (assoc :duration-in-ms duration-in-milliseconds)
         (assoc :valid-to  (java.sql.Timestamp/from (t/>> (t/now)
                                                          (t/new-duration duration-in-h :hours))))
         (assoc :created-by created-by)
         (assoc :leader-id created-by)
         (assoc :team-handle team-handle)))))


(defn get-link-info [hash]
  (info (str "Getting link info for hash:  " hash))
  (sql/links-get-link-by-hash
   db-common/datasource
   {:hash hash}))
