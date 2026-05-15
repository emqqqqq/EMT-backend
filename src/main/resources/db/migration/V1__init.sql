CREATE TABLE country (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    name VARCHAR(255),
    continent VARCHAR(255)
);

CREATE TABLE author (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    name VARCHAR(255),
    surname VARCHAR(255),
    country_id BIGINT,
    created_at TIMESTAMP,
    updated_at TIMESTAMP
);

CREATE TABLE book (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    name VARCHAR(255),
    category VARCHAR(50),
    author_id BIGINT,
    state VARCHAR(50),
    available_copies INT,
    created_at TIMESTAMP,
    updated_at TIMESTAMP
);

CREATE TABLE activity_log (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    book_name VARCHAR(255) NOT NULL,
    event_time TIMESTAMP NOT NULL,
    event_type VARCHAR(50) NOT NULL
);

CREATE TABLE unavailable_book_log (
    id BIGINT PRIMARY KEY AUTO_INCREMENT,
    book_name VARCHAR(255) NOT NULL,
    event_time TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP
);

CREATE TABLE book_history (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    book_id BIGINT,
    created_at DATETIME
);

CREATE TABLE book_history_events (
    book_history_id BIGINT,
    event VARCHAR(255),
    FOREIGN KEY (book_history_id) REFERENCES book_history(id)
);

CREATE TABLE users (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    username VARCHAR(255),
    email VARCHAR(255),
    name VARCHAR(255),
    surname VARCHAR(255),
    password VARCHAR(255),
    role VARCHAR(50),
    created_at TIMESTAMP,
    updated_at TIMESTAMP
);

INSERT INTO country (id, name, continent) VALUES (1, 'United Kingdom', 'Europe');
INSERT INTO country (id, name, continent) VALUES (2, 'United States','USA');

INSERT INTO author (id, name, surname, country_id, created_at, updated_at)
VALUES (1, 'J.R.R.', 'Tolkien', 1, NOW(), NOW());

INSERT INTO author (id, name, surname, country_id, created_at, updated_at)
VALUES (2, 'George', 'Orwell', 1, NOW(), NOW());

INSERT INTO book (name, category, author_id, state, available_copies, created_at, updated_at)
VALUES
('The Hobbit', 'FANTASY', 1, 'GOOD', 5, NOW(), NOW()),
('1984', 'SCIENCE_FICTION', 2, 'GOOD', 3, NOW(), NOW()),
('Test Book Bad', 'NOVEL', 1, 'BAD', 1, NOW(), NOW());

CREATE TABLE wish_list_item (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    user_id BIGINT,
    book_id BIGINT
);