--\i C:/Users/rusha/Desktop/lab7/test_data.sql

-- === 1. Coordinates ===

INSERT INTO coordinates (x, y) VALUES (100, 50.5);
INSERT INTO coordinates (x, y) VALUES (200, 75.0);
INSERT INTO coordinates (x, y) VALUES (300, -12.4);
INSERT INTO coordinates (x, y) VALUES (400, 99.9);
INSERT INTO coordinates (x, y) VALUES (500, 0.0);

-- === 2. Location ===
INSERT INTO location (x, y, z, name) VALUES (10, 20.5, 30, 'TownA');
INSERT INTO location (x, y, z, name) VALUES (40, 50.0, 60, 'TownB');
INSERT INTO location (x, y, z, name) VALUES (70, 80.1, 90, 'TownC');
INSERT INTO location (x, y, z, name) VALUES (15, 25.0, 35, 'TownD');
INSERT INTO location (x, y, z, name) VALUES (45, 55.5, 65, 'TownE');

-- === 3. Address ===
INSERT INTO address (street, town_id) VALUES ('Lenina 10', 1);
INSERT INTO address (street, town_id) VALUES ('Pushkina 5', 2);
INSERT INTO address (street, town_id) VALUES ('Kirova 20', 3);
INSERT INTO address (street, town_id) VALUES ('Gagarina 7', 4);
INSERT INTO address (street, town_id) VALUES ('Sovetskaya 15', 5);

-- === 4. Organization ===
INSERT INTO organization (annual_turnover, type, official_address_id) VALUES (100000.0, 'FIRED', 1);
INSERT INTO organization (annual_turnover, type, official_address_id) VALUES (200000.0, 'FIRED', 2);
INSERT INTO organization (annual_turnover, type, official_address_id) VALUES (150000.0, 'GOVERNMENT', 3);
INSERT INTO organization (annual_turnover, type, official_address_id) VALUES (175000.0, 'FIRED', 4);
INSERT INTO organization (annual_turnover, type, official_address_id) VALUES (220000.0, 'FIRED', 5);

-- воркеры
-- Иван принадлежит пользователю 1
INSERT INTO worker (name, coordinates_id, creation_date, salary, start_date, end_date, status, organization_id, owner_id)
VALUES ('Danya', 1, now(), 40000, now(), null, 'HIRED', 1, 7);

-- Анна принадлежит пользователю 1
INSERT INTO worker (name, coordinates_id, creation_date, salary, start_date, end_date, status, organization_id, owner_id)
VALUES ('Anna', 2, now(), 50000, now(), null, 'RECOMMENDED_FOR_PROMOTION', 2, 7);

-- Сергей принадлежит пользователю 2
INSERT INTO worker (name, coordinates_id, creation_date, salary, start_date, end_date, status, organization_id, owner_id)
VALUES ('Sergey', 3, now(), 60000, now(), null, 'FIRED', 3, 2);

-- Ольга принадлежит пользователю 2
INSERT INTO worker (name, coordinates_id, creation_date, salary, start_date, end_date, status, organization_id, owner_id)
VALUES ('Olga', 4, now(), 70000, now(), null, 'PROBATION', 4, 3);

-- Дмитрий принадлежит пользователю 1
INSERT INTO worker (name, coordinates_id, creation_date, salary, start_date, end_date, status, organization_id, owner_id)
VALUES ('Dmitry', 5, now(), 80000, now(), null, 'HIRED', 5, 7);
