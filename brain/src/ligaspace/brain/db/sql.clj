(ns ligaspace.brain.db.sql
  (:require [hugsql.core :as hugsql]))

(hugsql/def-db-fns "ligaspace/brain/db/sql/users.sql")
(hugsql/def-db-fns "ligaspace/brain/db/sql/teams.sql")
(hugsql/def-db-fns "ligaspace/brain/db/sql/links.sql")
