--liquibase formatted sql

--changeset farmer:001-initial-schema

--comment create table:farmer
CREATE TABLE IF NOT EXISTS farmer (

    id VARCHAR(100) NOT NULL PRIMARY KEY,

	phoneNumber VARCHAR(10) NOT NULL,

	farmerName VARCHAR(25) NOT NULL,

	stateName VARCHAR(25) NOT NULL,

	districtName VARCHAR(25) NOT NULL,

    villageName VARCHAR(25) NOT NULL,

    language VARCHAR(5) NOT NULL,

    translatedPhoneNumber VARCHAR(10) NOT NULL,

    translatedFarmerName VARCHAR(25) NOT NULL,

    translatedStateName VARCHAR(25) NOT NULL,

    translatedDistrictName VARCHAR(25) NOT NULL,

    translatedVillageName VARCHAR(25) NOT NULL
);

--comment create index:farmer language
CREATE INDEX IF NOT EXISTS language_index ON farmer(language);