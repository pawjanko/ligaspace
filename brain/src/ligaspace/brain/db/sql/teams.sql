-- src/ligaspace/brain/db/sql/teams.sql
-- Teams


-- :name sql-save-team :returning-execute :one
-- :doc Save team
INSERT INTO team (
    id, 
    handle, 
    name, 
    leader,
    logo_url, 
    last_change)
VALUES (
    :id, 
    :handle,
    :name, 
    :leader, 
    :logo-url,
    :last-change)
RETURNING *


-- :name sql-count-by-handle :query :one
-- :doc Get team by handle
SELECT COUNT(*) FROM team
WHERE handle = :handle


-- :name sql-add-user-to-team :returning-execute :one
-- :doc Save team
INSERT INTO team_user_ (
    user_id, 
    team_id)
VALUES (
    :user-id, 
    :team-id
    )
RETURNING *


