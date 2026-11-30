--liquibase formatted sql

--changeset ireznikov:1
CREATE TABLE IF NOT EXISTS wallet.wallet
(
    id UUID PRIMARY KEY DEFAULT gen_random_uuid() ,
    owner_id UUID NOT NULL ,
    balance NUMERIC(19, 2) NOT NULL DEFAULT 0 ,
    wallet_type VARCHAR(50) NOT NULL ,
    credit_line BIGINT NOT NULL DEFAULT 0 ,
    interest_rate NUMERIC(4, 2) NOT NULL ,
    interest_accrual NUMERIC(19, 2) ,
    created TIMESTAMP ,
    modified TIMESTAMP 
);