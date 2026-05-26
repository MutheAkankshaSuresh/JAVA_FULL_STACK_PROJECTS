CREATE DATABASE IF NOT EXISTS railwaydb;
USE railwaydb;

CREATE TABLE IF NOT EXISTS train (
    train_id INT PRIMARY KEY,
    train_name VARCHAR(100) NOT NULL,
    source VARCHAR(100) NOT NULL,
    destination VARCHAR(100) NOT NULL
);

CREATE TABLE IF NOT EXISTS passenger (
    passenger_id INT PRIMARY KEY,
    passenger_name VARCHAR(100) NOT NULL,
    age INT NOT NULL,
    train_id INT NOT NULL,
    CONSTRAINT fk_passenger_train
        FOREIGN KEY (train_id)
        REFERENCES train(train_id)
        ON DELETE CASCADE
);

