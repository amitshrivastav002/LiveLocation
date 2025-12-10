CREATE TABLE share_session (
    id              BIGSERIAL PRIMARY KEY,
    share_id        VARCHAR(64) UNIQUE NOT NULL,
    active          BOOLEAN NOT NULL DEFAULT TRUE,
    created_at      TIMESTAMP NOT NULL DEFAULT NOW(),
    last_latitude   DOUBLE PRECISION,
    last_longitude  DOUBLE PRECISION,
    last_accuracy_m DOUBLE PRECISION,
    last_updated_at TIMESTAMP
);
