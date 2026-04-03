CREATE DATABASE PartitionDemo;
GO
USE PartitionDemo;

CREATE TABLE user_male (
    id INT IDENTITY PRIMARY KEY,
    name NVARCHAR(100),
    gender NVARCHAR(10)
);

CREATE TABLE user_female (
    id INT IDENTITY PRIMARY KEY,
    name NVARCHAR(100),
    gender NVARCHAR(10)
);

CREATE TABLE user_basic (
    id INT IDENTITY PRIMARY KEY,
    name NVARCHAR(100)
);

CREATE TABLE user_detail (
    user_id INT,
    address NVARCHAR(255),
    phone NVARCHAR(20)
);

CREATE TABLE user_active (
    id INT IDENTITY PRIMARY KEY,
    name NVARCHAR(100)
);

CREATE TABLE user_inactive (
    id INT IDENTITY PRIMARY KEY,
    name NVARCHAR(100)
);