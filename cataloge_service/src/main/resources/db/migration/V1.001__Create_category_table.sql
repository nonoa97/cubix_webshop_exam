CREATE SEQUENCE category_seq
    START WITH 1
    INCREMENT BY 50;

CREATE TABLE category (
                          id INT4 NOT NULL,
                          name VARCHAR(255),
                          CONSTRAINT category_pkey PRIMARY KEY (id)
);

