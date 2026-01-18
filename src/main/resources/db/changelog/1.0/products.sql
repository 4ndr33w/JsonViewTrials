--liquibase formatted sql
--changeset Andr33w:itk-project-002
--logicalFilePath:1.0/products.sql

CREATE TABLE IF NOT EXISTS products (
    id      UUID            PRIMARY KEY,
    name    TEXT,
    price   DECIMAL(10,2)
);

--rollback DROP TABLE IF EXISTS products;