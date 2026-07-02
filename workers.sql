-- workers_corrected.sql
CREATE TABLE users (
    id SERIAL PRIMARY KEY,
    login VARCHAR(255) NOT NULL UNIQUE,
    password_md5 VARCHAR(255) NOT NULL
);

CREATE TABLE coordinates (
    id SERIAL PRIMARY KEY,
    x INTEGER NOT NULL CHECK (x <= 612),
    y DOUBLE PRECISION NOT NULL
);

CREATE TABLE location (
    id SERIAL PRIMARY KEY,
    x BIGINT NOT NULL,
    y DOUBLE PRECISION NOT NULL,
    z BIGINT NOT NULL,
    name VARCHAR(255)
);

CREATE TABLE address (
    id SERIAL PRIMARY KEY,
    street VARCHAR(255),
    town_id INTEGER NOT NULL REFERENCES location(id) ON DELETE CASCADE
);

CREATE TABLE organization (
    id SERIAL PRIMARY KEY,
    annual_turnover NUMERIC(20,2) NOT NULL CHECK (annual_turnover > 0),
    type VARCHAR(50),
    official_address_id INTEGER NOT NULL REFERENCES address(id) ON DELETE CASCADE
);

-- Сначала создаем тип
CREATE TYPE worker_status AS ENUM ('HIRED', 'FIRED', 'REGULAR');

CREATE TABLE worker (
    id SERIAL PRIMARY KEY,
    name VARCHAR(255) NOT NULL CHECK (name <> ''),
    coordinates_id INTEGER NOT NULL REFERENCES coordinates(id) ON DELETE CASCADE,
    creation_date TIMESTAMP NOT NULL DEFAULT now(),
    salary DOUBLE PRECISION CHECK (salary > 0),
    start_date TIMESTAMP NOT NULL,
    end_date TIMESTAMP,
    status worker_status NOT NULL,
    organization_id INTEGER REFERENCES organization(id) ON DELETE CASCADE,
    owner_id INTEGER REFERENCES users(id) ON DELETE CASCADE
);

-- Индексы создаем отдельно
CREATE INDEX idx_worker_owner ON worker(owner_id);
CREATE INDEX idx_worker_id ON worker(id);