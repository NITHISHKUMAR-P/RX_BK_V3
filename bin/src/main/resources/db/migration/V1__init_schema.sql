CREATE SCHEMA IF NOT EXISTS ration;

CREATE TABLE ration.shops (
    shop_id BIGSERIAL PRIMARY KEY,
    shop_name VARCHAR(255),
    location VARCHAR(255)
);

CREATE TABLE ration.ration_shops (
    id BIGSERIAL PRIMARY KEY,
    ration_number VARCHAR(255) UNIQUE NOT NULL,
    shop_id BIGINT NOT NULL,
    CONSTRAINT fk_rationshop_shop FOREIGN KEY (shop_id) REFERENCES ration.shops(shop_id)
);

CREATE TABLE ration.ration_card (
    ration_number VARCHAR(255) NOT NULL,
    ration_shop_id BIGINT NOT NULL,
    aadhaar_number VARCHAR(255) UNIQUE NOT NULL,
    phone_number VARCHAR(255) NOT NULL,
    CONSTRAINT pk_ration_card PRIMARY KEY (ration_number, ration_shop_id),
    CONSTRAINT fk_rationcard_rationshop FOREIGN KEY (ration_shop_id) REFERENCES ration.ration_shops(id)
);

CREATE TABLE ration.users (
    id BIGSERIAL PRIMARY KEY,
    name VARCHAR(255),
    phone_number VARCHAR(255) UNIQUE NOT NULL,
    ration_number VARCHAR(255) UNIQUE NOT NULL,
    email VARCHAR(255),
    password VARCHAR(255),
    shop_id BIGINT NOT NULL,
    aadhar_authenticated BOOLEAN NOT NULL,
    CONSTRAINT fk_user_shop FOREIGN KEY (shop_id) REFERENCES ration.shops(shop_id)
);
