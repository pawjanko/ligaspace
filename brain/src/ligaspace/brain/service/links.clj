(ns ligaspace.brain.service.links
  (:require
   [ligaspace.brain.db.links :as db-links]
   [tick.alpha.api :as t]
   [ligaspace.brain.db.teams :as db-teams]
   [ligaspace.brain.exceptions :as exceptions]))

(defn generate-team-invite-link
  [_request]
  (let [team-handle (get-in _request [:path-params :team-handle])
        user-id-claims (get-in _request [:claims :sub])
        db-result (db-links/create-team-invite user-id-claims team-handle 3)]

    (if (not (nil? db-result))
      {:status 201
       :body   {:link (str "http://localhost:8280/links/" (:hash db-result))}}
      {:status 500})))


(def hash-schema
  [:hash [:and
          [:string]
          [:re {:error/message "Hash może się składać jedynie ze znaków alfanumerycznych"} #"^[a-z0-9]+$"]]])


(def fetch-link-info-schema
  {:body [:map
          {:error/message "Pole nie może być puste"}
          hash-schema]})


(def join-team-schema
  {:body [:map
          {:error/message "Pole nie może być puste"}
          hash-schema]})


(defn fetch-link-info
  [_request]
  (let [hash     (get-in _request [:body-params :hash])
        db-link  (db-links/get-link-info hash)
        valid-to (:valid-to db-link)]
    (if (or (nil? db-link)
            (t/> (t/now) valid-to))
      {:status 404
       :body   {}}
      {:status 200
       :body (select-keys db-link [:hash :team-name :team-handle])})))


(defn join-team
  [_request]
  (let [hash     (get-in _request [:body-params :hash])
        db-link  (db-links/get-link-info hash)
        valid-to (:valid-to db-link)
        team-id (:team-id db-link)
        user-id-claims (get-in _request [:claims :sub])]
    (println "----->@" team-id)
    (if (or (nil? db-link)
            (t/> (t/now) valid-to))
      {:status 404
       :body   {}}
      (do
        (let [user-teams-ids (map #(:id %) (db-teams/get-teams-of-the-user user-id-claims))]
          (println user-teams-ids)
          (if (some #{team-id} user-teams-ids)
            {:status 400
             :body {:ls-validation "Już należysz do tego zespołu!"}}
            (do
              (db-teams/add-user-to-team user-id-claims team-id)
              {:status 200
               :body {}})))))))
