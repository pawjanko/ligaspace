(ns ligaspace.brain.teams.validations
  (:require
   [ligaspace.brain.exceptions :as exceptions]
   [ligaspace.brain.db.teams :as db-teams]))


(defn fetch-teams [_request]
  (let [user-id (get-in _request [:path-params :user-id])
        user-id-claims (get-in _request [:claims :sub])]
    (when (not (= user-id user-id-claims))
      (throw (exceptions/forbidden-exception "user-id different from one in claims")))))


(defn validate-handle-uniquness [handle]
  (when (db-teams/handle-exists? handle)
    (throw (exceptions/validation-exception
            (str "Handle is not unique: " handle)
            {:team-handle ["Uchwyt użytkownika już istnieje"]}))))


(def fetch-teams-schema
  {:path [:map
          [:user-id  uuid?]]})

(def create-team-schema
  {:body [:map
          {:error/message "Pole nie może być puste"}
          [:team-name [:string {:min           4
                                :max           40
                                :error/message "Nazwa drużyny powinna mieć od 4 do 40 znaków długości"}]]
          [:team-handle  [:and

                          [:string {:error/message "Uchwyt drużyny powinien mieć od 4 do 20 znaków długości"
                                    :min           4
                                    :max           20}]
                          [:re {:error/message "Uchwyt drużyny może się składać jedynie ze znaków alfanumerycznych i _"} #"^[a-zA-Z0-9-]+$"]]]]})
