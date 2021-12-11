-- :name link-save-link :returning-execute :one
-- :doc Save link
INSERT INTO
    link (
        hash,
        type,
        created_at,
        duration_in_ms,
        valid_to,
        created_by,
        team_id
    )
SELECT
    v.hash,
    v.type,
    v.created_at,
    v.duration_in_ms,
    v.valid_to,
    v.created_by,
    t.id
FROM
    (
        VALUES
            (
                :hash,
                :type,
                CAST(:created-at AS TIMESTAMP),
                CAST(:duration-in-ms AS BIGINT),
                CAST(:valid-to AS TIMESTAMP),
                CAST(:created-by AS UUID)
            )
    ) v (
        hash,
        type,
        created_at,
        duration_in_ms,
        valid_to,
        created_by
    )
    INNER JOIN team t ON t.handle = :team-handle
WHERE
    t.leader = :leader-id RETURNING *;


-- :name links-get-link-by-hash :query :one
-- :doc Get link by hash
SELECT
    l.*, t.handle AS team_handle, t.name AS team_name
FROM
    link l
INNER JOIN team t ON t.id = l.team_id
WHERE
    l.hash = :hash;