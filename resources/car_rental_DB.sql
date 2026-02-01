DROP TABLE IF EXISTS rentals;
DROP TABLE IF EXISTS cars;
DROP TABLE IF EXISTS customers;


CREATE TABLE cars (
                      id SERIAL PRIMARY KEY,
                      brand VARCHAR(50) NOT NULL,
                      model VARCHAR(50) NOT NULL,
                      base_price DOUBLE PRECISION NOT NULL,
                      is_available BOOLEAN DEFAULT TRUE,


                      car_type VARCHAR(20) NOT NULL,
                      luxury_tax DOUBLE PRECISION DEFAULT 0.0
);


CREATE TABLE customers (
                           id SERIAL PRIMARY KEY,
                           name VARCHAR(100) NOT NULL,
                           email VARCHAR(100) UNIQUE NOT NULL,
                           phone VARCHAR(20) NOT NULL
);


CREATE TABLE rentals (
                         id SERIAL PRIMARY KEY,
                         car_id INT REFERENCES cars(id) ON DELETE CASCADE,
                         customer_id INT REFERENCES customers(id) ON DELETE CASCADE,
                         rental_days INT NOT NULL,
                         total_price DOUBLE PRECISION NOT NULL,
                         rental_date TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);




INSERT INTO cars (brand, model, base_price, is_available, car_type, luxury_tax) VALUES
                                                                                    ('Toyota', 'AE86 Trueno', 40.0, true, 'Economy', 0.0),
                                                                                    ('Honda', 'Civic', 35.0, true, 'Economy', 0.0),
                                                                                    ('Mercedes', 'S-Class', 200.0, true, 'Luxury', 1.5),
                                                                                    ('Rolls-Royce', 'Phantom', 500.0, true, 'Luxury', 3.0),
                                                                                    ('Ford', 'Mustang', 120.0, true, 'Economy', 0.0);


INSERT INTO customers (name, email, phone) VALUES
                                               ('Jonathan Joestar', 'jojo.part1@speedwagon.fd', '+44 20 7946 0123'),
                                               ('Joseph Joestar', 'oh.my.god@hermit.purple', '+1 212 555 0199'),
                                               ('Jotaro Kujo', 'yare.yare@daze.jp', '+81 90 1234 5678'),
                                               ('Dio Brando', 'kono.dio.da@za.warudo', '+20 100 666 9999'),
                                               ('Giorno Giovanna', 'kono.yume@passione.it', '+39 06 6982 4321'),
                                               ('Robert E. O. Speedwagon', 'best.waifu@foundation.org', '+44 7700 900077'),
                                               ('Jean Pierre Polnareff', 'silver.chariot@toilet.fr', '+33 1 98 76 54 32');


INSERT INTO rentals (car_id, customer_id, rental_days, total_price) VALUES
    (3, 3, 5, 1500.0);


INSERT INTO rentals (car_id, customer_id, rental_days, total_price) VALUES
    (1, 2, 1, 40.0);