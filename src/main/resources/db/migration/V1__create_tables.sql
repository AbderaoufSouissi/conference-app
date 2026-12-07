-- Database schema: conference management

CREATE TABLE conference (
                            id BIGINT GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
                            name TEXT NOT NULL,
                            city TEXT NOT NULL,
                            venue TEXT NOT NULL,
                            time_zone TEXT NOT NULL,
                            starts_on DATE NOT NULL,
                            ends_on DATE NOT NULL,
                            cfp_opens_at TIMESTAMPTZ NOT NULL,
                            cfp_closes_at TIMESTAMPTZ NOT NULL
);

CREATE TABLE speaker (
                         id BIGINT GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
                         name TEXT NOT NULL,
                         email TEXT NOT NULL UNIQUE,
                         job_title TEXT,
                         company TEXT,
                         bio TEXT,
                         github_username TEXT UNIQUE,
                         avatar_url TEXT
);

CREATE TABLE submission (
                            id BIGINT GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
                            conference_id BIGINT NOT NULL REFERENCES conference (id),
                            speaker_id BIGINT NOT NULL REFERENCES speaker (id),
                            title TEXT NOT NULL,
                            description TEXT NOT NULL,
                            level TEXT NOT NULL,
                            format TEXT NOT NULL,
                            track TEXT NOT NULL,
                            status TEXT NOT NULL,
                            submitted_at TIMESTAMPTZ NOT NULL
);

CREATE TABLE session (
                         id BIGINT GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
                         conference_id BIGINT NOT NULL REFERENCES conference (id),
                         submission_id BIGINT NOT NULL UNIQUE REFERENCES submission (id),
                         room TEXT NOT NULL,
                         starts_at TIMESTAMPTZ NOT NULL,
                         ends_at TIMESTAMPTZ NOT NULL
);

CREATE TABLE schedule_break (
                                id BIGINT GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
                                conference_id BIGINT NOT NULL REFERENCES conference (id),
                                label TEXT NOT NULL,
                                starts_at TIMESTAMPTZ NOT NULL,
                                ends_at TIMESTAMPTZ NOT NULL
);
