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
    :logo_url,
    :last-change)
RETURNING *




-- INSERT INTO teams (
--     id, 
--     handle, 
--     name, 
--     leader,
--     logo_url, 
--     last_change)
-- VALUES (
--     'f1b23c48-38a5-4bbb-be59-0d6b949da90f'::uuid, 
--     'xyz',
--     'xyzName', 
--     '8a049912-9090-4231-90c8-b68b8d66016e'::uuid, 
--     'foo-photo',
--     now())
-- RETURNING *


-- INSERT INTO teams_users (
--   team_id,
--   user_id)
-- VALUES (
--     'f1b23c48-38a5-4bbb-be59-0d6b949da90f'::uuid,
--     '8a049912-9090-4231-90c8-b68b8d66016e'::uuid
-- )
-- RETURNING *