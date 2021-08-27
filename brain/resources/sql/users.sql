-- users.sql

-- name: fetch
-- fn: first
select *
from users
where id = :id

-- name: insert
-- fn: first
insert into users (id, username)
values (:id, :username)
returning *