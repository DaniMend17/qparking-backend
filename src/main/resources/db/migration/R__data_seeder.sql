INSERT INTO roles(role_id, role_name, description)
VALUES (1, 'ROLE_ADMIN', 'General qparking admin'),
       (2, 'ROLE_USER', 'Qparking normal user');

CREATE
EXTENSION IF NOT EXISTS pgcrypto;
INSERT INTO users(user_id, first_name, last_name, phone_number, email,
                  password, credit, platform, created_at, updated_at)
VALUES (1, 'Daniel', 'Mendoza', '7331191402',
        'daniel@gmail.com', crypt('daniel123', gen_salt('bf')),
        0.00, 'WEB', CURRENT_TIMESTAMP, CURRENT_TIMESTAMP),
       (2, 'Aileen', 'Mendoza', '7331191403',
        'aileen@gmail.com', crypt('aileen123', gen_salt('bf')),
        0.00, 'WEB', CURRENT_TIMESTAMP, CURRENT_TIMESTAMP),
       (3, 'Matias', 'Hernandez', '7331191404',
        'matias@gmail.com', crypt('matias123', gen_salt('bf')),
        0.00, 'MOBILE', CURRENT_TIMESTAMP, CURRENT_TIMESTAMP),
       (4, 'Hector', 'Flores', '7331191405',
        'hector@gmail.com', crypt('hector123', gen_salt('bf')),
        0.00, 'MOBILE', CURRENT_TIMESTAMP, CURRENT_TIMESTAMP);

INSERT
INTO user_roles(user_id, role_id)
VALUES (1, 1),
       (2, 2);

INSERT INTO parkings(parking_id, user_id, parking_name, commission_rate, hourly_rate,
                     flat_rate, latitude, longitude, created_at, updated_at)
VALUES (1, 1, 'Galerias metepec', 'HOURLY',
        20.55, NULL, 123456, -123456,
        CURRENT_TIMESTAMP, CURRENT_TIMESTAMP),
       (2, 2, 'Plaza las Americas', 'FLAT',
        NULL, 53.23, 567890, -567890,
        CURRENT_TIMESTAMP, CURRENT_TIMESTAMP);

INSERT INTO parking_schedules(parking_schedule_id, parking_id, weekday, is_open, opening_time, closing_time)
VALUES (1, 2, 'MONDAY', true, '08:00:00', '19:00:00'),
       (2, 2, 'FRIDAY', true, '08:00:00', '19:00:00'),
       (3, 2, 'SATURDAY', true, '08:00:00', '19:00:00');

INSERT INTO parking_roles(parking_role_id, parking_id, parking_role_name,
                          commission_period, commission_value, created_at, updated_at)
VALUES (1, 1, 'Proveedor Sigma alimentos',
        'FLAT', '17.46', CURRENT_TIMESTAMP,
        CURRENT_TIMESTAMP),
       (2, 1, 'Seguridad privada',
        'FLAT', '5.17', CURRENT_TIMESTAMP,
        CURRENT_TIMESTAMP),
       (3, 2, 'Distribuidor Nutrisa',
        'HOURLY', '8.79', CURRENT_TIMESTAMP,
        CURRENT_TIMESTAMP),
       (4, 2, 'Proveedor Liverpool',
        'HOURLY', '13.98', CURRENT_TIMESTAMP,
        CURRENT_TIMESTAMP);

INSERT INTO parking_role_applications(parking_role_application_id, parking_id, user_id,
                                      parking_role_id, application_status,
                                      created_at, updated_at)
VALUES (1, 2, 3, 3,
        'PENDING', CURRENT_TIMESTAMP, CURRENT_TIMESTAMP),
       (2, 2, 4, 4,
        'PENDING', CURRENT_TIMESTAMP, CURRENT_TIMESTAMP);

INSERT INTO parking_access_readers(parking_access_reader_id, parking_id, access_name,
                                   is_entry, is_active, created_at, updated_at)
VALUES (1, 2, 'A1', true, true,
        CURRENT_TIMESTAMP, CURRENT_TIMESTAMP),
       (2, 2, 'A2', false, true,
        CURRENT_TIMESTAMP, CURRENT_TIMESTAMP),
       (3, 2, 'A3', true, false,
        CURRENT_TIMESTAMP, CURRENT_TIMESTAMP);