CREATE SEQUENCE product_seq
    START WITH 1
    INCREMENT BY 50;

CREATE TABLE product (
                         id INT4 NOT NULL,
                         name VARCHAR(255),
                         price DOUBLE PRECISION,
                         category_id INTEGER,
                         CONSTRAINT product_pkey PRIMARY KEY (id),
                         CONSTRAINT fk_product_category FOREIGN KEY (category_id) REFERENCES category(id)
);
