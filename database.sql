CREATE DATABASE IF NOT EXISTS sportsync_db;
USE sportsync_db;
CREATE TABLE IF NOT EXISTS tournaments (
 id INT PRIMARY KEY,
 name VARCHAR(100) NOT NULL,
 sport VARCHAR(50) NOT NULL,
 tournament_date DATE NOT NULL,
 total_teams INT NOT NULL,
 winner VARCHAR(100),
 status VARCHAR(30) NOT NULL
);
