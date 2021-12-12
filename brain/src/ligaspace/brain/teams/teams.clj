(ns ligaspace.brain.teams.teams
  (:require
   [ligaspace.brain.teams.validations :as validations]
   [ligaspace.brain.db.teams :as db-teams]))


(defn fetch-teams-handler
  [_request]
  {:status 200
   :body   (map
            (fn [result-entry] ; TODO should it be here or in db???
              {:name     (:name result-entry)
               :handle   (:handle result-entry)
               :logo-url (:logo-url result-entry)})
            (db-teams/get-teams-of-the-user (get-in _request [:claims :sub])))})


(defn fetch-single-team-handler
  [_request]
  (let [result (db-teams/get-single-team (get-in _request [:path-params :team-handle]))]
    (if (nil? result)
      {:status 404}
      {:status 200
       :body   result})))


(defn create-team-handler
  [_request]
  (let [team-handle (get-in _request [:body-params :team-handle])
        team-name (get-in _request [:body-params :team-name])
        user-id-claims (get-in _request [:claims :sub])]
    (validations/validate-handle-uniquness team-handle)
      ; TODO validate how many teams single user may create
    (db-teams/create-team {:handle team-handle
                           :name team-name
                           :leader (java.util.UUID/fromString user-id-claims)
                           :logo-url nil})) ; TODO
  {:status 201
   :body   {}})



