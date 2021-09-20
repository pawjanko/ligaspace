(ns ligaspace.brain.keycloak_sync
  (:gen-class)
  (:require [langohr.core      :as rmq]
            [langohr.channel   :as lch]
            [langohr.consumers :as lc]
            [taoensso.timbre :as timbre :refer [info]]
            [mount.core :refer [defstate]]
            [cheshire.core :as json]
            [ligaspace.brain.db.users :as db-users]
            [clojure.set :refer [rename-keys]]
            [tick.alpha.api :as t]))

; TODO lot of changes here

(defn convert-payload [message]
  (-> message
      (select-keys [:userId])
      (rename-keys {:userId :id})
      (update :id #(java.util.UUID/fromString %))
      (assoc :username (get-in message [:details :username]))
      (assoc :first-name (get-in message [:details :first_name]))
      (assoc :last-name (get-in message [:details :last_name]))
      (assoc :email (get-in message [:details :email]))
      (assoc :profile-picture-url nil)
      (assoc :email-verified false)
      (assoc :last-change (java.sql.Timestamp/from (t/now)))))


(defn -message-handler
  [_ _ ^bytes payload]
  (let [message (json/parse-string (String. payload "UTF-8") true)]
    (-> message
        (convert-payload)
        (db-users/create-user))))


(defn -message-handler-validate-email
  [_ _ ^bytes payload]
  (let [message (json/parse-string (String. payload "UTF-8") true)]
    (-> message
        (:userId)
        (java.util.UUID/fromString)
        (db-users/update-email-verified true (java.sql.Timestamp/from (t/now))))))

(defn -start-sync
  []
  (let [conn  (rmq/connect)
        ch-register    (lch/open conn)
        ch-validate-email    (lch/open conn)
        qname-register "KK.EVENT.CLIENT.LIGASPACE.SUCCESS.ligaspace.REGISTER"
        qname-validate-email "KK.EVENT.CLIENT.LIGASPACE.SUCCESS.ligaspace.VERIFY_EMAIL"] ; TODO what about update event?

    (info (format "Connected ch-register. Channel id: %d" (.getChannelNumber ch-register)))
    (info (format "Connected ch-validate-email. Channel id: %d" (.getChannelNumber ch-validate-email)))
    (lc/subscribe ch-register qname-register -message-handler {:auto-ack true})
    (lc/subscribe ch-validate-email qname-validate-email -message-handler-validate-email {:auto-ack true})
    [[ch-register ch-validate-email] conn]))


(defn -stop-sync
  [[[ch1 ch2] conn]]
  (rmq/close ch1)
  (rmq/close ch2)
  (rmq/close conn)
  (info "Disconnecting"))


(defstate keycloak-sync
  :start (-start-sync)
  :stop (-stop-sync keycloak-sync))
