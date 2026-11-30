--liquibase formatted sql

--changeset ireznikov:1
CREATE TABLE IF NOT EXISTS wallet.credentials
(
    id UUID PRIMARY KEY DEFAULT gen_random_uuid() ,
    username VARCHAR(64) NOT NULL UNIQUE ,
    password VARCHAR(254) ,
    created TIMESTAMP ,
    modified TIMESTAMP
    );