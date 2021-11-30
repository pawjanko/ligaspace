(ns ligaspace.brain.teams.validations
  (:require
   [ligaspace.brain.exceptions :as exceptions]
   [ligaspace.brain.db.teams :as db-teams]
   [ligaspace.brain.common.validations :as common-valid]))



(defn validate-handle-uniquness [handle]
  (when (db-teams/handle-exists? handle)
    (throw (exceptions/validation-exception
            (str "Handle is not unique: " handle)
            {:team-handle ["Uchwyt użytkownika już istnieje"]}))))


(def create-team-schema
  {:body [:map
          {:error/message "Pole nie może być puste"}
          [:team-name [:string {:min           4
                                :max           40
                                :error/message "Nazwa drużyny powinna mieć od 4 do 40 znaków długości"}]]
          common-valid/team-handle]})

(def fetch-single-team-schema
  {:path [:map common-valid/team-handle]})
