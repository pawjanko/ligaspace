-- users.sql

-- name: fetch
-- fn: first
select *
from users
where id = :id

-- name: insert
-- fn: first
insert into users (
    id, 
    username, 
    first_name, 
    last_name,
    email, 
    profile_picture_url,
    email_verified,    
    last_change)
values (
    :id, 
    :username,
    :first_name, 
    :last_name, 
    :email,
    :profile_picture_url,
    :email_verified,
    :last_change)
returning *