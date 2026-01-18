--liquibase formatted sql
--changeset Andr33w:itk-project-004
--logicalFilePath:1.0/order_products.sql

CREATE TABLE IF NOT EXISTS order_products (
    order_id    UUID NOT NULL,
    product_id  UUID NOT NULL,
    PRIMARY KEY (order_id, product_id),
    CONSTRAINT fk_order_products_order FOREIGN KEY (order_id) REFERENCES orders(id) ON DELETE CASCADE,
    CONSTRAINT fk_order_products_product FOREIGN KEY (product_id) REFERENCES products(id) ON DELETE RESTRICT
);

--rollback DROP TABLE IF EXISTS order_products;