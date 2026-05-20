-- Insert Addresses
INSERT INTO Address (id, street, city, state, zipCode, country) VALUES (1, '123 Main St', 'New York', 'NY', '10001', 'USA');
INSERT INTO Address (id, street, city, state, zipCode, country) VALUES (2, '456 Oak Ave', 'Los Angeles', 'CA', '90001', 'USA');
INSERT INTO Address (id, street, city, state, zipCode, country) VALUES (3, '789 Pine Rd', 'Chicago', 'IL', '60601', 'USA');
INSERT INTO Address (id, street, city, state, zipCode, country) VALUES (4, '321 Elm St', 'Houston', 'TX', '77001', 'USA');
INSERT INTO Address (id, street, city, state, zipCode, country) VALUES (5, '654 Maple Dr', 'Phoenix', 'AZ', '85001', 'USA');

-- Insert Customers
INSERT INTO Customer (id, firstName, lastName, email, phone, address_id) VALUES (1, 'John', 'Doe', 'john.doe@example.com', '+1-555-0101', 1);
INSERT INTO Customer (id, firstName, lastName, email, phone, address_id) VALUES (2, 'Jane', 'Smith', 'jane.smith@example.com', '+1-555-0102', 2);
INSERT INTO Customer (id, firstName, lastName, email, phone, address_id) VALUES (3, 'Robert', 'Johnson', 'robert.j@example.com', '+1-555-0103', 3);
INSERT INTO Customer (id, firstName, lastName, email, phone, address_id) VALUES (4, 'Emily', 'Williams', 'emily.w@example.com', '+1-555-0104', 4);
INSERT INTO Customer (id, firstName, lastName, email, phone, address_id) VALUES (5, 'Michael', 'Brown', 'michael.b@example.com', '+1-555-0105', 5);

-- Insert Categories
INSERT INTO Category (id, name, description) VALUES (1, 'Electronics', 'Electronic devices and gadgets');
INSERT INTO Category (id, name, description) VALUES (2, 'Computers', 'Laptops, desktops, and accessories');
INSERT INTO Category (id, name, description) VALUES (3, 'Mobile Phones', 'Smartphones and accessories');
INSERT INTO Category (id, name, description) VALUES (4, 'Home Appliances', 'Kitchen and home appliances');
INSERT INTO Category (id, name, description) VALUES (5, 'Gaming', 'Gaming consoles and accessories');
INSERT INTO Category (id, name, description) VALUES (6, 'Audio', 'Headphones, speakers, and audio equipment');

-- Insert Products
INSERT INTO Product (id, name, description, price, stockQuantity, brand) VALUES (1, 'Dell XPS 15', 'High-performance laptop with 16GB RAM', 1499.99, 25, 'Dell');
INSERT INTO Product (id, name, description, price, stockQuantity, brand) VALUES (2, 'MacBook Pro 14', 'Apple M3 chip, 512GB SSD', 1999.99, 15, 'Apple');
INSERT INTO Product (id, name, description, price, stockQuantity, brand) VALUES (3, 'iPhone 15 Pro', 'Latest iPhone with A17 chip', 1199.99, 50, 'Apple');
INSERT INTO Product (id, name, description, price, stockQuantity, brand) VALUES (4, 'Samsung Galaxy S24', 'Flagship Android smartphone', 999.99, 40, 'Samsung');
INSERT INTO Product (id, name, description, price, stockQuantity, brand) VALUES (5, 'Sony WH-1000XM5', 'Noise-cancelling wireless headphones', 399.99, 60, 'Sony');
INSERT INTO Product (id, name, description, price, stockQuantity, brand) VALUES (6, 'PlayStation 5', 'Latest gaming console from Sony', 499.99, 20, 'Sony');
INSERT INTO Product (id, name, description, price, stockQuantity, brand) VALUES (7, 'Xbox Series X', 'Microsoft gaming console', 499.99, 18, 'Microsoft');
INSERT INTO Product (id, name, description, price, stockQuantity, brand) VALUES (8, 'LG OLED TV 55"', '4K OLED Smart TV', 1799.99, 12, 'LG');
INSERT INTO Product (id, name, description, price, stockQuantity, brand) VALUES (9, 'Dyson V15 Vacuum', 'Cordless vacuum cleaner', 649.99, 30, 'Dyson');
INSERT INTO Product (id, name, description, price, stockQuantity, brand) VALUES (10, 'Ninja Air Fryer', 'Digital air fryer with multiple functions', 129.99, 45, 'Ninja');
INSERT INTO Product (id, name, description, price, stockQuantity, brand) VALUES (11, 'Logitech MX Master 3', 'Wireless ergonomic mouse', 99.99, 75, 'Logitech');
INSERT INTO Product (id, name, description, price, stockQuantity, brand) VALUES (12, 'Apple AirPods Pro', 'Wireless earbuds with active noise cancellation', 249.99, 80, 'Apple');
INSERT INTO Product (id, name, description, price, stockQuantity, brand) VALUES (13, 'Samsung 980 Pro SSD', '1TB NVMe M.2 Internal SSD', 149.99, 55, 'Samsung');
INSERT INTO Product (id, name, description, price, stockQuantity, brand) VALUES (14, 'HP LaserJet Printer', 'Wireless monochrome laser printer', 299.99, 35, 'HP');
INSERT INTO Product (id, name, description, price, stockQuantity, brand) VALUES (15, 'Bose SoundLink Speaker', 'Portable Bluetooth speaker', 179.99, 50, 'Bose');

-- Insert Product-Category relationships (Many-to-Many)
INSERT INTO product_category (product_id, category_id) VALUES (1, 1);
INSERT INTO product_category (product_id, category_id) VALUES (1, 2);
INSERT INTO product_category (product_id, category_id) VALUES (2, 1);
INSERT INTO product_category (product_id, category_id) VALUES (2, 2);
INSERT INTO product_category (product_id, category_id) VALUES (3, 1);
INSERT INTO product_category (product_id, category_id) VALUES (3, 3);
INSERT INTO product_category (product_id, category_id) VALUES (4, 1);
INSERT INTO product_category (product_id, category_id) VALUES (4, 3);
INSERT INTO product_category (product_id, category_id) VALUES (5, 1);
INSERT INTO product_category (product_id, category_id) VALUES (5, 6);
INSERT INTO product_category (product_id, category_id) VALUES (6, 1);
INSERT INTO product_category (product_id, category_id) VALUES (6, 5);
INSERT INTO product_category (product_id, category_id) VALUES (7, 1);
INSERT INTO product_category (product_id, category_id) VALUES (7, 5);
INSERT INTO product_category (product_id, category_id) VALUES (8, 1);
INSERT INTO product_category (product_id, category_id) VALUES (8, 4);
INSERT INTO product_category (product_id, category_id) VALUES (9, 4);
INSERT INTO product_category (product_id, category_id) VALUES (10, 4);
INSERT INTO product_category (product_id, category_id) VALUES (11, 1);
INSERT INTO product_category (product_id, category_id) VALUES (11, 2);
INSERT INTO product_category (product_id, category_id) VALUES (12, 1);
INSERT INTO product_category (product_id, category_id) VALUES (12, 6);
INSERT INTO product_category (product_id, category_id) VALUES (13, 1);
INSERT INTO product_category (product_id, category_id) VALUES (13, 2);
INSERT INTO product_category (product_id, category_id) VALUES (14, 1);
INSERT INTO product_category (product_id, category_id) VALUES (14, 2);
INSERT INTO product_category (product_id, category_id) VALUES (15, 1);
INSERT INTO product_category (product_id, category_id) VALUES (15, 6);

-- Insert Orders
INSERT INTO orders (id, orderDate, status, totalAmount, customer_id) VALUES (1, '2024-01-15 10:30:00', 'DELIVERED', 1899.98, 1);
INSERT INTO orders (id, orderDate, status, totalAmount, customer_id) VALUES (2, '2024-02-20 14:45:00', 'SHIPPED', 1249.98, 2);
INSERT INTO orders (id, orderDate, status, totalAmount, customer_id) VALUES (3, '2024-03-10 09:15:00', 'PROCESSING', 649.99, 3);
INSERT INTO orders (id, orderDate, status, totalAmount, customer_id) VALUES (4, '2024-04-05 16:20:00', 'DELIVERED', 2249.97, 4);
INSERT INTO orders (id, orderDate, status, totalAmount, customer_id) VALUES (5, '2024-05-01 11:00:00', 'PENDING', 549.98, 5);
INSERT INTO orders (id, orderDate, status, totalAmount, customer_id) VALUES (6, '2024-05-08 13:30:00', 'PROCESSING', 1599.98, 1);
INSERT INTO orders (id, orderDate, status, totalAmount, customer_id) VALUES (7, '2024-05-10 10:00:00', 'PENDING', 749.97, 3);

-- Insert OrderItems
-- Order 1 items (Customer 1)
INSERT INTO OrderItem (id, quantity, unitPrice, subtotal, order_id, product_id) VALUES (1, 1, 1499.99, 1499.99, 1, 1);
INSERT INTO OrderItem (id, quantity, unitPrice, subtotal, order_id, product_id) VALUES (2, 1, 399.99, 399.99, 1, 5);

-- Order 2 items (Customer 2)
INSERT INTO OrderItem (id, quantity, unitPrice, subtotal, order_id, product_id) VALUES (3, 1, 1199.99, 1199.99, 2, 3);
INSERT INTO OrderItem (id, quantity, unitPrice, subtotal, order_id, product_id) VALUES (4, 1, 49.99, 49.99, 2, 11);

-- Order 3 items (Customer 3)
INSERT INTO OrderItem (id, quantity, unitPrice, subtotal, order_id, product_id) VALUES (5, 1, 649.99, 649.99, 3, 9);

-- Order 4 items (Customer 4)
INSERT INTO OrderItem (id, quantity, unitPrice, subtotal, order_id, product_id) VALUES (6, 1, 1999.99, 1999.99, 4, 2);
INSERT INTO OrderItem (id, quantity, unitPrice, subtotal, order_id, product_id) VALUES (7, 1, 249.99, 249.99, 4, 12);

-- Order 5 items (Customer 5)
INSERT INTO OrderItem (id, quantity, unitPrice, subtotal, order_id, product_id) VALUES (8, 1, 499.99, 499.99, 5, 6);
INSERT INTO OrderItem (id, quantity, unitPrice, subtotal, order_id, product_id) VALUES (9, 1, 49.99, 49.99, 5, 11);

-- Order 6 items (Customer 1 - repeat customer)
INSERT INTO OrderItem (id, quantity, unitPrice, subtotal, order_id, product_id) VALUES (10, 1, 999.99, 999.99, 6, 4);
INSERT INTO OrderItem (id, quantity, unitPrice, subtotal, order_id, product_id) VALUES (11, 2, 299.99, 599.99, 6, 14);

-- Order 7 items (Customer 3 - repeat customer)
INSERT INTO OrderItem (id, quantity, unitPrice, subtotal, order_id, product_id) VALUES (12, 1, 499.99, 499.99, 7, 7);
INSERT INTO OrderItem (id, quantity, unitPrice, subtotal, order_id, product_id) VALUES (13, 1, 249.99, 249.99, 7, 12);

-- Update sequences to continue from the last inserted ID
ALTER SEQUENCE address_seq RESTART WITH 6;
ALTER SEQUENCE customer_seq RESTART WITH 6;
ALTER SEQUENCE category_seq RESTART WITH 7;
ALTER SEQUENCE product_seq RESTART WITH 16;
ALTER SEQUENCE orders_seq RESTART WITH 8;
ALTER SEQUENCE orderitem_seq RESTART WITH 14;
