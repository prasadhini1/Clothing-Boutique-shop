CREATE DATABASE IF NOT EXISTS style_stop_68;
USE style_stop_68;

CREATE TABLE IF NOT EXISTS users (
    username VARCHAR(50) PRIMARY KEY,
    password VARCHAR(50) NOT NULL,
    role VARCHAR(20) NOT NULL
);

INSERT INTO users (username, password, role) VALUES 
('admin', 'admin123', 'Manager'),
('clerk', 'clerk123', 'Clerk');

CREATE TABLE IF NOT EXISTS products (
    id INT AUTO_INCREMENT PRIMARY KEY,
    name VARCHAR(100) NOT NULL,
    category VARCHAR(50) NOT NULL,
    size VARCHAR(10) NOT NULL,
    price DOUBLE NOT NULL,
    stock_quantity INT NOT NULL
);

INSERT INTO products (name, category, size, price, stock_quantity) VALUES 
('T-Shirt', 'Men', 'M', 15.99, 20),
('Jeans', 'Women', 'S', 29.99, 5),
('Jacket', 'Kids', 'L', 35.50, 8);
