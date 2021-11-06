-- src/ligaspace/brain/db/sql/users.sql
-- Users


-- :name sql-get-by-id :query :one
-- :doc Get user by id
SELECT * FROM user_
WHERE id = :id


-- :name sql-save-user :returning-execute :one
-- :doc Save user
INSERT INTO user_ (
    id, 
    username, 
    first_name, 
    last_name,
    email, 
    profile_picture_url,
    email_verified,    
    last_change)
VALUES (
    :id, 
    :username,
    :first-name, 
    :last-name, 
    :email,
    :profile-picture-url,
    :email-verified,
    :last-change)
RETURNING *


-- :name sql-update-email-verified :returning-execute :one
-- :doc Update email verfied
UPDATE user_
SET email_verified = :email-verified,
    last_change = :last-change
WHERE id = :id
RETURNING *
