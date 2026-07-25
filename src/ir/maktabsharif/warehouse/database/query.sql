CREATE DATABASE hw18;

CREATE TABLE products (
                          id BIGSERIAL,
                          name VARCHAR,
                          price DECIMAL,
                          quantity INTEGER
);

CREATE TABLE suppliers (
                           id BIGSERIAL,
                           company_name VARCHAR,
                           phone VARCHAR
);