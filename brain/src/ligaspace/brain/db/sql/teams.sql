-- :name team-save-team :returning-execute :one
-- :doc Save team
INSERT INTO
    team (
        id,
        handle,
        name,
        leader,
        logo_url,
        last_change
    )
VALUES
    (
        :id,
        :handle,
        :name,
        :leader,
        :logo-url,
        :last-change
    ) RETURNING *;

-- :name team-get-single-team-by-handle :query :one
-- :doc Get single team by handle
SELECT
    t.handle,
    t.name,
    t.logo_url,
    t.leader,
    json_agg(
        json_build_object(
            'user-id',
            u.id,
            'username',
            u.username,
            'first-name',
            u.first_name,
            'last-name',
            u.last_name,
            'profile-picture-url',
            u.profile_picture_url
        )
    ) as members
FROM
    team t
    INNER JOIN team_user_ tu ON tu.team_id = t.id
    INNER JOIN user_ u ON u.id = tu.user_id
where
    t.handle = :handle
GROUP BY
    t.id;

-- :name team-get-teams-of-user :query :many
-- :doc Get all teams of the user 
SELECT
    t.id,
    t.handle,
    t.name,
    t.logo_url
FROM
    team t
    INNER JOIN team_user_ tu ON tu.team_id = t.id
WHERE
    tu.user_id = :user-id;

-- :name team-count-by-handle :query :one
-- :doc Count teams by handle
SELECT
    COUNT(*)
FROM
    team
WHERE
    handle = :handle;

-- :name team-add-user-to-team :returning-execute :one
-- :doc Add user to team
INSERT INTO
    team_user_ (user_id, team_id)
VALUES
    (:user-id, :team-id) RETURNING *;