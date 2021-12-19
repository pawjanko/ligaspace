(ns ligaspace.brain.service.users
  (:require
   [ligaspace.brain.db.users :as db-users]))

(def username-schema
  [:username [:and
          [:string]
          [:re {:error/message "Nazwa użytkownika może się składać jedynie ze znaków alfanumerycznych"} #"^[a-zA-Z0-9]+$"]]]) ; TODO is # of chars to check?

(def fetch-user-schema
  {:path [:map
          {:error/message "Pole nie może być puste"}
          username-schema]})


(defn fetch-user
  [_request]
  (let [username (get-in _request [:path-params :username])
        user  (db-users/fetch-user-username username)]
    (if (nil? user)
      {:status 404
       :body   {}}
      {:status 200
       :body (select-keys user [:username :first-name :last-name :profile-picture-url])})))
