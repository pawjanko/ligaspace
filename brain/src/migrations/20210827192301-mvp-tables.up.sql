CREATE TABLE IF NOT EXISTS user_ (
   id UUID PRIMARY KEY UNIQUE NOT NULL,
   username TEXT UNIQUE NOT NULL,
   first_name TEXT NOT NULL,
   last_name TEXT NOT NULL,
   email TEXT UNIQUE NOT NULL,
   profile_picture_url TEXT UNIQUE,
   email_verified BOOLEAN NOT NULL,
   last_change TIMESTAMP NOT NULL
);

--;;
CREATE TABLE IF NOT EXISTS team (
   id UUID PRIMARY KEY UNIQUE NOT NULL,
   handle TEXT UNIQUE NOT NULL,
   name TEXT NOT NULL,
   leader UUID REFERENCES user_ (id),
   logo_url TEXT UNIQUE,
   last_change TIMESTAMP NOT NULL
);

--;;
CREATE TABLE IF NOT EXISTS team_user_ (
   team_id UUID REFERENCES team (id),
   user_id UUID REFERENCES user_ (id),
   PRIMARY KEY (team_id, user_id)
);

--;;
CREATE TABLE IF NOT EXISTS link (
   hash TEXT PRIMARY KEY UNIQUE NOT NULL,
   type TEXT NOT NULL,
   created_at TIMESTAMP NOT NULL,
   duration_in_ms BIGSERIAL NOT NULL,
   valid_to TIMESTAMP NOT NULL,
   created_by UUID REFERENCES user_ (id) NOT NULL,
   team_id UUID REFERENCES team (id) NOT NULL
);