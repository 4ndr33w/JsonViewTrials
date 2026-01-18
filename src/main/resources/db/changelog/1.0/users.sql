--liquibase formatted sql
--changeset Andr33w:itk-project-001
--logicalFilePath:1.0/users.sql

CREATE TABLE IF NOT EXISTS users (

    id          UUID            PRIMARY KEY,
    version     INTEGER,
    name        TEXT            NOT NULL,
    last_name   TEXT,
    email       TEXT            NOT NULL UNIQUE,
    birth_date  DATE,
    created_at  TIMESTAMPTZ     NOT NULL DEFAULT now(),
    updated_at  TIMESTAMPTZ     NOT NULL DEFAULT now(),
    deleted_at  TIMESTAMPTZ,
    is_deleted  BOOLEAN         NOT NULL DEFAULT FALSE,
    deleted_by  UUID
);

--rollback DROP TABLE IF EXISTS users;