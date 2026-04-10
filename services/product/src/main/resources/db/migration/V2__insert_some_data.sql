INSERT INTO category (name, description) VALUES
('Electronics', 'Devices and gadgets'),
('Books', 'Educational and entertainment books'),
('Clothing', 'Men and women clothing');

INSERT INTO product (name, description, price, available_quantity, category_id)
VALUES
('Laptop', 'Dell Inspiron 15', 15000, 10,
 (SELECT id FROM category WHERE name = 'Electronics')),

('Smartphone', 'Samsung Galaxy S21', 12000, 15,
 (SELECT id FROM category WHERE name = 'Electronics')),

('Headphones', 'Wireless headphones', 800, 25,
 (SELECT id FROM category WHERE name = 'Electronics'));

INSERT INTO product (name, description, price, available_quantity, category_id)
VALUES
('Spring Boot Book', 'Learn Spring Boot', 300, 20,
 (SELECT id FROM category WHERE name = 'Books')),

('Clean Code Book', 'A Handbook of Agile Software Craftsmanship', 450, 12,
 (SELECT id FROM category WHERE name = 'Books'));

INSERT INTO product (name, description, price, available_quantity, category_id)
VALUES
('T-Shirt', 'Cotton T-shirt', 150, 30,
 (SELECT id FROM category WHERE name = 'Clothing')),

('Jeans', 'Blue denim jeans', 400, 18,
 (SELECT id FROM category WHERE name = 'Clothing'));