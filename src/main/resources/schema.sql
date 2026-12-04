CREATE TABLE IF NOT EXISTS users (
    username VARCHAR(50) PRIMARY KEY,
    password VARCHAR(255) NOT NULL,
    enabled BOOLEAN NOT NULL
    );

CREATE TABLE IF NOT EXISTS authorities (
    username VARCHAR(50) NOT NULL REFERENCES users(username),
    authority VARCHAR(50) NOT NULL,
    PRIMARY KEY (username, authority)
    );