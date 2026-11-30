-- BankEase database setup / preservation note
-- This script intentionally contains no DROP DATABASE or DROP TABLE statements.
-- If the existing database already contains customer data, DO NOT recreate it.
CREATE DATABASE IF NOT EXISTS bankease;
USE bankease;
-- Spring Boot / Hibernate ddl-auto=update adds the AccountRequest and Notification
-- tables when the application starts. Back up the database before the first upgraded run.
