
CREATE TABLE IF NOT EXISTS Student (
    id SERIAL PRIMARY KEY,
    name VARCHAR(255) UNIQUE NOT NULL CHECK(name <> ''),
    age INTEGER DEFAULT 20 CHECK(age >= 16)
);


CREATE TABLE IF NOT EXISTS Faculty (
    id SERIAL PRIMARY KEY,
    faculty_name VARCHAR(255) NOT NULL,
    color VARCHAR(50) NOT NULL,
    CONSTRAINT unique_faculty_color UNIQUE(faculty_name, color)
);