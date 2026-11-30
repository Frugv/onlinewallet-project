--liquibase formatted sql

--changeset ireznikov:1
CREATE TABLE IF NOT EXISTS owner.document
(
    id UUID PRIMARY KEY DEFAULT gen_random_uuid(),
    owner_id UUID NOT NULL ,
    document_type VARCHAR(50) NOT NULL ,
    series VARCHAR(12) NOT NULL UNIQUE ,
    number VARCHAR(12) NOT NULL UNIQUE ,
    issued_by VARCHAR(255) NOT NULL ,
    issued_when DATE NOT NULL ,
    valid_until DATE NOT NULL ,
    created VARCHAR(32) ,
    modified VARCHAR(32)
);