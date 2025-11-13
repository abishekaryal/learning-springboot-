-- liquibase formatted sql
-- changeset abishek-aryal:customer-create-v1      CONTEXT:DEV
-- precondition onFail:CONTINUE onError:HALT
 CREATE TABLE IF NOT EXISTS `customers`
 (
     id             INT              AUTO_INCREMENT NOT NULL,
     full_name      VARCHAR(225)        NOT NULL,
     email          VARCHAR(225)        NOT NULL,
     password      VARCHAR(225)        NOT NULL,
     phone_number  VARCHAR (255)        NULL,
     CONSTRAINT pk_customers        PRIMARY KEY (id)



 );
-- changeset abishek-aryal:postes-alter-v1 context:dev
-- preconditions onFail:CONTINUE onError: HALT
ALTER TABLE `customers`

    ADD created_at TIMESTAMP NOT NULL,
    ADD updated_at TIMESTAMP NOT NULL;
