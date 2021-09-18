CREATE TABLE IF NOT EXISTS users (
   id UUID PRIMARY KEY UNIQUE NOT NULL,
   username TEXT UNIQUE NOT NULL,
   first_name TEXT NOT NULL,
   last_name TEXT NOT NULL,
   email TEXT UNIQUE NOT NULL,
   profile_picture_url TEXT UNIQUE,
   email_verified BOOLEAN NOT NULL,
   last_change TIMESTAMP NOT NULL   
);