(ns ligaspace.brain.db.hugsql.sql-teams 
  (:require [hugsql.core :as hugsql]))


(hugsql/def-db-fns "ligaspace/brain/db/sql/teams.sql")
