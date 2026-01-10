CREATE TABLE Personiees (
    person_id SERIAL PRIMARY KEY,
    name VARCHAR(100) NOT NULL,
    age INTEGER NOT NULL,
    has_license BOOLEAN NOT NULL
);
CREATE TABLE Carss (
    car_id SERIAL PRIMARY KEY,
    brand VARCHAR(100) NOT NULL,
    model VARCHAR(100) NOT NULL,
    price NUMERIC(10, 2) NOT NULL
);
CREATE TABLE Usages (
    usage_id SERIAL PRIMARY KEY,
    person_id INTEGER REFERENCES Person(person_id),
    car_id INTEGER REFERENCES Car(car_id)
);