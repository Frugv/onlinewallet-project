--liquibase formatted sql

--changeset ireznikov:1
CREATE TABLE IF NOT EXISTS wallet.transactions
(
    id UUID PRIMARY KEY DEFAULT gen_random_uuid(),
    transaction_type VARCHAR(64) NOT NULL ,
    money NUMERIC(19, 2) ,
    transaction_owner UUID NOT NULL ,
    target_owner UUID NOT NULL ,
    created TIMESTAMP ,
    modified TIMESTAMP
);