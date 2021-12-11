(ns ligaspace.brain.service.links
  (:require
   [ligaspace.brain.db.links :as db-links]
   [tick.alpha.api :as t]))

(defn generate-team-invite-link
  [_request]
  (let [team-handle (get-in _request [:path-params :team-handle])
        user-id-claims (get-in _request [:claims :sub])
        db-result (db-links/create-team-invite user-id-claims team-handle 3)]

    (if (not (nil? db-result))
      {:status 201
       :body   {:link (str "http://localhost:8280/links/" (:hash db-result))}}
      {:status 500})))


(def fetch-link-info-schema
  {:body [:map
          {:error/message "Pole nie może być puste"}
          [:hash [:and 
                   [:string]
                   [:re {:error/message "Hash może się składać jedynie ze znaków alfanumerycznych"} #"^[a-z0-9]+$"]]]]})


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
       :body (select-keys db-link [:team-id :team-name :team-handle])})))


