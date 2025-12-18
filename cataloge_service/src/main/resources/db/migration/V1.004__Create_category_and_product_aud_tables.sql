CREATE SEQUENCE category_aud_seq
    START WITH 1
    INCREMENT BY 50;

CREATE SEQUENCE product_aud_seq
    START WITH 1
    INCREMENT BY 50;


CREATE TABLE category_aud (
                              id INTEGER NOT NULL,
                              rev INTEGER NOT NULL,
                              revtype SMALLINT,
                              name VARCHAR(255),
                              CONSTRAINT category_aud_pkey PRIMARY KEY (id, rev),
                              CONSTRAINT fk_category_aud_revinfo FOREIGN KEY (rev) REFERENCES revinfo(rev)
);

CREATE TABLE product_aud (
                             id INTEGER NOT NULL,
                             rev INTEGER NOT NULL,
                             revtype SMALLINT,
                             name VARCHAR(255),
                             price DOUBLE PRECISION,
                             category_id INTEGER,
                             CONSTRAINT product_aud_pkey PRIMARY KEY (id, rev),
                             CONSTRAINT fk_product_aud_revinfo FOREIGN KEY (rev) REFERENCES revinfo(rev)
);