--liquibase formatted sql

--changeset pl:1
CREATE TABLE dummy (id BIGINT NOT NULL PRIMARY KEY);
--rollback DROP TABLE dummy;

--changeset pl:2
CREATE TABLE position (
  id BIGINT UNSIGNED NOT NULL PRIMARY KEY,
  seq_num SMALLINT UNSIGNED NOT NULL,
  name VARCHAR(255) NOT NULL,
  description VARCHAR(500),
  record_state ENUM('CURRENT','DELETED') DEFAULT 'CURRENT',
  created_at TIMESTAMP NOT NULL DEFAULT current_timestamp,
  updated_at TIMESTAMP,
  last_action_by BIGINT UNSIGNED,
  company_id MEDIUMINT UNSIGNED NOT NULL,
  CONSTRAINT uq_company_id_seqNum UNIQUE (company_id, seq_num)
) ENGINE=InnoDB DEFAULT CHARSET=UTF8MB4;
--rollback DROP TABLE position;

--changeset pl:3
CREATE TABLE department (
  id BIGINT UNSIGNED NOT NULL PRIMARY KEY,
  seq_num SMALLINT UNSIGNED NOT NULL,
  name VARCHAR(255) NOT NULL,
  description VARCHAR(500),
  head BIGINT UNSIGNED NOT NULL,
  cost_center VARCHAR(20),
  revenue_center VARCHAR(20),
  desired_size SMALLINT UNSIGNED,
  record_state ENUM('CURRENT','DELETED') DEFAULT 'CURRENT',
  created_at TIMESTAMP NOT NULL DEFAULT current_timestamp,
  updated_at TIMESTAMP,
  last_action_by BIGINT UNSIGNED,
  company_id MEDIUMINT UNSIGNED NOT NULL,
  CONSTRAINT uq_department_company_id_seq_num UNIQUE (company_id, seq_num)
) ENGINE=InnoDB DEFAULT CHARSET=UTF8MB4;
--rollback DROP TABLE department;

--changeset pl:4
CREATE TABLE contract (
  id BIGINT UNSIGNED NOT NULL PRIMARY KEY,
  seq_num SMALLINT UNSIGNED NOT NULL,
  name VARCHAR(255) NOT NULL,
  description VARCHAR(500),
  salary BIGINT UNSIGNED NOT NULL,
  weekly_hours TINYINT UNSIGNED NOT NULL DEFAULT 40,
  vacation_per_year TINYINT UNSIGNED NOT NULL DEFAULT 20,
  department BIGINT UNSIGNED,
  position BIGINT UNSIGNED,
  record_state ENUM('CURRENT','DELETED') DEFAULT 'CURRENT',
  created_at TIMESTAMP NOT NULL DEFAULT current_timestamp,
  updated_at TIMESTAMP,
  last_action_by BIGINT UNSIGNED,
  company_id MEDIUMINT UNSIGNED NOT NULL,
  CONSTRAINT uq_contract_company_id_seqNum UNIQUE (company_id, seq_num)
) ENGINE=InnoDB DEFAULT CHARSET=UTF8MB4;
--rollback DROP TABLE contract;
