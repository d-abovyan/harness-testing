--liquibase formatted sql

--changeset pl:1
CREATE TABLE dummy (id BIGINT NOT NULL PRIMARY KEY);
--rollback DROP TABLE dummy;
