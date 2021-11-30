(ns ligaspace.brain.service.validations
  (:require [ligaspace.brain.common.validations :as common-valid]))


(def generate-team-invite-schema
  {:path [:map common-valid/team-handle]})
