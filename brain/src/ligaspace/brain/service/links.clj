(ns ligaspace.brain.service.links
  (:require
   [ligaspace.brain.db.links :as db-links]))

(defn generate-team-invite-link
  [_request]
  (let [team-handle (get-in _request [:path-params :team-handle])
        user-id-claims (get-in _request [:claims :sub])
        db-result (db-links/create-team-invite user-id-claims team-handle 3)]

    (if (not (nil? db-result))
      {:status 201
       :body   {:link (str "http://localhost:8280/links/" (:hash db-result))}}
      {:status 500})))
