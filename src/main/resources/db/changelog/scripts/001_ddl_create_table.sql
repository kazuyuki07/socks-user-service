CREATE TABLE IF NOT EXISTS privilege (
    id SERIAL PRIMARY KEY,
    system_name VARCHAR(30) NOT NULL,
    description TEXT NOT NULL
);

CREATE TABLE IF NOT EXISTS role (
    id SERIAL PRIMARY KEY,
    name VARCHAR(20) NOT NULL UNIQUE,
    description TEXT NOT NULL
);

CREATE TABLE IF NOT EXISTS "user" (
    id SERIAL PRIMARY KEY,
    first_name VARCHAR(50) NOT NULL,
    last_name VARCHAR(50) NOT NULL,
    surname VARCHAR(50) NOT NULL,
    company VARCHAR(50) NOT NULL,
    phone_number VARCHAR(20) UNIQUE NOT NULL,
    email VARCHAR(80) UNIQUE NOT NULL,
    status VARCHAR(10) NOT NULL CHECK (status IN ('ACTIVE', 'BLOCK')),
    role_id BIGINT REFERENCES role(id) NOT NULL
);

CREATE TABLE IF NOT EXISTS role_privilege (
    id SERIAL PRIMARY KEY,
    role_id BIGINT REFERENCES role(id) NOT NULL,
    privilege_id BIGINT REFERENCES privilege(id) NOT NULL
);