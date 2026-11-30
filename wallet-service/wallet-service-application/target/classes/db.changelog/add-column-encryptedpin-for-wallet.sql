--liquibase formatted sql

--changeset ireznikov:1
ALTER TABLE wallet.wallet
    ADD COLUMN encrypted_pin VARCHAR(254) ;