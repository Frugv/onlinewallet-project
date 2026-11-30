--liquibase formatted sql

--changeset ireznikov:1
CREATE TABLE IF NOT EXISTS owner.owner
(
    id UUID PRIMARY KEY DEFAULT gen_random_uuid() ,
    auth_id UUID NOT NULL UNIQUE ,
    first_name VARCHAR(64) ,
    last_name VARCHAR(64) ,
    birth_date DATE ,
    email VARCHAR(254) ,
    phone_number VARCHAR(20) ,
    address VARCHAR(255) ,
    created TIMESTAMP ,
    modified TIMESTAMP
);