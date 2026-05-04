DELETE FROM users_data;
DELETE FROM master;
DELETE FROM service;

INSERT INTO service (name, cost, duration) VALUES ('Стрижка женская', 1500.00, 60);
INSERT INTO service (name, cost, duration) VALUES ('Стрижка мужская', 800.00, 30);
INSERT INTO service (name, cost, duration) VALUES ('Маникюр', 1000.00, 45);
INSERT INTO service (name, cost, duration) VALUES ('Массаж', 2000.00, 60);

INSERT INTO master (full_name, position, phone) VALUES ('Иванова Анна Петровна', 'Парикмахер', '+7-999-123-45-67');
INSERT INTO master (full_name, position, phone) VALUES ('Петров Сергей Иванович', 'Парикмахер', '+7-999-234-56-78');
INSERT INTO master (full_name, position, phone) VALUES ('Сидорова Елена Васильевна', 'Маникюрша', '+7-999-345-67-89');