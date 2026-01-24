CREATE TABLE  customers (
                            id SERIAL PRIMARY KEY,
                            name VARCHAR(100) NOT NULL,
                            email VARCHAR(100) NOT NULL UNIQUE,
                            phone VARCHAR(20)
);

CREATE TABLE  cars (
                       id SERIAL PRIMARY KEY,
                       brand VARCHAR(50) NOT NULL,
                       model VARCHAR(50) NOT NULL,
                       car_type VARCHAR(20) NOT NULL,
                       price_per_day DECIMAL(10, 2) NOT NULL CHECK (price_per_day > 0),
);

CREATE TABLE IF NOT EXISTS rentals (
                                       id SERIAL PRIMARY KEY,
                                       customer_id INT NOT NULL,
                                       car_id INT NOT NULL,
                                       rental_date TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
                                       days_rented INT NOT NULL CHECK (days_rented > 0),
    total_price DECIMAL(10, 2),


    CONSTRAINT fk_customer FOREIGN KEY (customer_id) REFERENCES customers(id) ON DELETE CASCADE,
    CONSTRAINT fk_car FOREIGN KEY (car_id) REFERENCES cars(id) ON DELETE CASCADE
    );


INSERT INTO customers (name, email, phone) VALUES
                                               ('Jotaro Kujo', 'yare.yare@speedwagon.fd', '+819012345678'),
                                               ('Dio Brando', 'kono.dio.da@vampire.com', '+201234567890'),
                                               ('Giorno Giovanna', 'gangstar@passione.it', '+391234567890'),
                                               ('Joseph Joestar', 'oh.my.god@joestar.com', '+12125550199')
    ON CONFLICT (email) DO NOTHING;


INSERT INTO cars (brand, model, car_type, price_per_day, is_available) VALUES
                                                                           ('Toyota', 'Camry', 'Economy', 50.00, true),
                                                                           ('Tesla', 'Cybertruck', 'Electric', 120.00, true),
                                                                           ('Rolls-Royce', 'Phantom', 'Luxury', 500.00, true),
                                                                           ('Fiat', '500', 'Economy', 30.00, true);


INSERT INTO rentals (customer_id, car_id, rental_date, days_rented, total_price) VALUES
                                                                                     (2, 3, '1989-01-01 23:00:00', 100, 55000.00),
                                                                                     (1, 1, '2023-10-05 12:00:00', 2, 100.00);