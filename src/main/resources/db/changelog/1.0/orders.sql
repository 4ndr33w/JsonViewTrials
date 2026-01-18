--liquibase formatted sql
--changeset Andr33w:itk-project-003
--logicalFilePath:1.0/orders.sql

CREATE TABLE IF NOT EXISTS orders (
	id              UUID        PRIMARY KEY,
	version         INTEGER     NOT NULL DEFAULT 0,
	user_id         UUID        NOT NULL,
	order_status    TEXT,
	created_at      TIMESTAMPTZ NOT NULL DEFAULT now(),
	updated_at      TIMESTAMPTZ NOT NULL DEFAULT now(),
	cancelled_at    TIMESTAMPTZ,
	is_cancelled    BOOLEAN     NOT NULL DEFAULT FALSE,
	cancelled_by    UUID,
	is_delivered    BOOLEAN     NOT NULL DEFAULT FALSE,
	delivered_at    TIMESTAMPTZ,
	CONSTRAINT fk_order_user FOREIGN KEY (user_id) REFERENCES users(id) ON DELETE CASCADE
);

--rollback DROP TABLE IF EXISTS orders;