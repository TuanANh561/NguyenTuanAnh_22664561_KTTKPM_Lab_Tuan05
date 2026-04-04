CREATE DATABASE micro_order_db;
CREATE DATABASE micro_payment_db;
CREATE DATABASE micro_shipping_db;

USE micro_order_db;
CREATE TABLE orders (
    id INT AUTO_INCREMENT PRIMARY KEY,
    product VARCHAR(100)
);

USE micro_payment_db;
CREATE TABLE payments (
    id INT AUTO_INCREMENT PRIMARY KEY,
    order_id INT,
    amount DOUBLE
);

USE micro_shipping_db;
CREATE TABLE shipping (
    id INT AUTO_INCREMENT PRIMARY KEY,
    order_id INT,
    address VARCHAR(255)
);