CREATE DATABASE hospital;
GO

USE hospital;
GO

CREATE TABLE pacientes (
    id INT IDENTITY(1,1) PRIMARY KEY,
    nome VARCHAR(100) NOT NULL,
    idade INT NOT NULL,
    peso FLOAT NOT NULL,
    altura FLOAT NOT NULL
);
GO
