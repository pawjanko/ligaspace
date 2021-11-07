(ns ligaspace.brain.teams.teams
  (:require
   [ligaspace.brain.teams.validations :as validations]
   [ligaspace.brain.db.teams :as db-teams]))


(defn fetch-teams-handler
  [_request]
  (validations/fetch-teams _request)
  {:status 200
   :body   [{:name        "Pogromcy Lewego"
             :picture-url "http://localhost:5000/static/profile.webp"}
            {:name        "Pogromcy Prawego"
             :picture-url "http://localhost:5000/static/profile.webp"}]})


(defn create-team-handler
  [_request]
  (let [team-handle (get-in _request [:body-params :team-handle])
        team-name (get-in _request [:body-params :team-name])
        user-id-claims (get-in _request [:claims :sub])]
      (validations/validate-handle-uniquness team-handle)
    (db-teams/create-team {:handle team-handle
                           :name team-name
                           :leader (java.util.UUID/fromString user-id-claims)
                           :logo-url team-handle}))
  {:status 201
   :body {}
   #_:body #_"Pomyślnie utworzono drużynę"})



