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


-- :name sql-get-teams-of-user :query :many
-- :doc Get teams of the user 
SELECT
t.handle, 
t.name, 
t.logo_url,
u.username AS user_username, 
u.first_name AS user_first_name, 
u.last_name AS user_last_name
FROM team t 
INNER JOIN team_user_ tu ON tu.team_id = t.id
INNER JOIN user_ u ON tu.user_id = u.id
WHERE tu.user_id = :user-id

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


