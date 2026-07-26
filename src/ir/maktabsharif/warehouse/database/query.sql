CREATE DATABASE hw18;

CREATE TABLE products (
                          id BIGSERIAL PRIMARY KEY ,
                          name VARCHAR,
                          price DECIMAL,
                          quantity INTEGER
);

CREATE TABLE suppliers (
                           id BIGSERIAL PRIMARY KEY ,
                           company_name VARCHAR,
                           phone VARCHAR
);