(ns ligaspace.brain.teams.teams
  (:require
   [ligaspace.brain.teams.validations :as validations]
   [ligaspace.brain.db.teams :as db-teams]))


(defn fetch-teams-handler
  [_request]
  {:status 200
   :body   (db-teams/get-teams-of-the-user (get-in _request [:claims :sub]))})


(defn fetch-single-team-handler
  [_request]
  {:status 200 ; TODO this endpoint should not be secured
   :body   (db-teams/get-single-team (get-in _request [:path-params :team-handle])) #_{:handle          "legia"
            :name            "Legia Warszawa"
            :logo-url        "http://localhost:5000/static/legia2.png"
            :leader-username "0773805b60-262f65@inbox.mailtrap.io"
            :members         [{:username            "0773805b60-262f65@inbox.mailtrap.io"
                               :first-name          "Paweł"
                               :last-name           "Nowak"
                               :profile-picture-url "http://localhost:5000/static/profile.webp"}]}})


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
   :body {}
   #_:body #_"Pomyślnie utworzono drużynę"})



