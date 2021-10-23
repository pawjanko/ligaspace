(ns ligaspace.brain.teams.validations
  (:require
   [ligaspace.brain.exceptions :as exceptions]))


(defn fetch-teams [_request]
  (let [user-id (get-in _request [:path-params :user-id])
        user-id-claims (get-in _request [:claims :sub])]
    (when (not (= user-id user-id-claims))
      (throw (exceptions/forbidden-exception "user-id different from one in claims")))))

(defn create-team [_request]
  (comment)) ; TODO limit on created teams

(def fetch-teams-schema {:path [:map
                                [:user-id  uuid?]]})

(def create-team-schema {:body [:map
                                [:team-name string?]
                                [:team-handle string?]]})