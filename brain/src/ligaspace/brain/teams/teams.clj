(ns ligaspace.brain.teams.teams
  (:require
   [ligaspace.brain.teams.validations :as validations]))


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
  (validations/create-team _request)
  {:status 200
   :body "Pomyślnie utworzono drużynę"})



