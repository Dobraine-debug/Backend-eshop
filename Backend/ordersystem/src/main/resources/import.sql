INSERT INTO supplier(name, phone, email, address) VALUES ('Serious Electronics', '0312345678', 'serious.electronics@example.com', 'Storgatan 12');
INSERT INTO supplier(name, phone, email, address) VALUES ('Happy Home Appliances', '0319876543', 'happyhomeappliances@example.com', 'Stockholmsgatan 18');
INSERT INTO supplier(name, phone, email, address) VALUES ('GoatGames', '0311212121', 'goatgames@example.com', 'Konstgatan 2');
INSERT INTO supplier(name, phone, email, address) VALUES ('AI Electronics', '0319898989', 'aielectronics@example.com', 'Ostgatan 42');
INSERT INTO supplier(name, phone, email, address) VALUES ('Quality Home', '0315656565', 'qualityhomes@example.com', 'Kanelgatan 13');
INSERT INTO supplier(name, phone, email, address) VALUES ('Sell Phones', '0313434343', 'sellphones@example.com', 'alexandergatan 5');

INSERT INTO purchase_order(employee_id, supplier_id, order_date, eta, status) VALUES (1, 1, '2026-12-05', '2026-12-12', 'ORDERED');
INSERT INTO purchase_order(employee_id, supplier_id, order_date, eta, status) VALUES (2, 2, '2026-12-05', '2026-12-12', 'ORDERED');
INSERT INTO purchase_order(employee_id, supplier_id, order_date, eta, status) VALUES (2, 5, '2026-12-05', '2026-12-12', 'ORDERED');
INSERT INTO purchase_order(employee_id, supplier_id, order_date, eta, status) VALUES (2, 4, '2026-12-06', '2026-12-13', 'ORDERED');
INSERT INTO purchase_order(employee_id, supplier_id, order_date, eta, status) VALUES (1, 2, '2026-12-06', '2026-12-13', 'ORDERED');
INSERT INTO purchase_order(employee_id, supplier_id, order_date, eta, status) VALUES (1, 3, '2026-12-06', '2026-12-13', 'ORDERED');
INSERT INTO purchase_order(employee_id, supplier_id, order_date, eta, status) VALUES (1, 3, '2026-12-07', '2026-12-14', 'ORDERED');
INSERT INTO purchase_order(employee_id, supplier_id, order_date, eta, status) VALUES (1, 4, '2026-12-07', '2026-12-14', 'ORDERED');

INSERT INTO purchase_order_line(purchase_order, article_id, quantity) VALUES (1, 6, 10);  -- Benson 2km ultra cable
INSERT INTO purchase_order_line(purchase_order, article_id, quantity) VALUES (1, 10, 15); -- Apple 99iFruit
INSERT INTO purchase_order_line(purchase_order, article_id, quantity) VALUES (1, 11, 15) -- Android T-800

    -- Purchase Order 2: Happy Home Appliances
INSERT INTO purchase_order_line(purchase_order, article_id, quantity) VALUES (2, 7, 10);  -- Ultra action blender
INSERT INTO purchase_order_line(purchase_order, article_id, quantity) VALUES (2, 8, 5);   -- Hurricane air conditioner
INSERT INTO purchase_order_line(purchase_order, article_id, quantity) VALUES (2, 9, 15);  -- Mega Vacuum home edition

    -- Purchase Order 3: Quality Home
INSERT INTO purchase_order_line(purchase_order, article_id, quantity) VALUES (3, 5, 10);  -- Mjolnir-5000 construction hammer

    -- Purchase Order 4: AI Electronics
INSERT INTO purchase_order_line(purchase_order, article_id, quantity) VALUES (4, 12, 5);  -- GMR-Computer 5000
INSERT INTO purchase_order_line(purchase_order, article_id, quantity) VALUES (4, 13, 10); -- Office computer Beige edition
INSERT INTO purchase_order_line(purchase_order, article_id, quantity) VALUES (4, 14, 5);  -- Porta-bot

    -- Purchase Order 5: Happy Home Appliances
INSERT INTO purchase_order_line(purchase_order, article_id, quantity) VALUES (5, 7, 15);  -- Ultra action blender
INSERT INTO purchase_order_line(purchase_order, article_id, quantity) VALUES (5, 9, 10);  -- Mega Vacuum home edition

    -- Purchase Order 6: GoatGames
INSERT INTO purchase_order_line(purchase_order, article_id, quantity) VALUES (6, 1, 20);  -- Action Bob
INSERT INTO purchase_order_line(purchase_order, article_id, quantity) VALUES (6, 2, 15);  -- World War 5

    -- Purchase Order 7: GoatGames
INSERT INTO purchase_order_line(purchase_order, article_id, quantity) VALUES (7, 3, 15);  -- Labyrinths & Lamiae
INSERT INTO purchase_order_line(purchase_order, article_id, quantity) VALUES (7, 4, 10);  -- X-treme Dodgeball

    -- Purchase Order 8: AI Electronics
INSERT INTO purchase_order_line(purchase_order, article_id, quantity) VALUES (8, 12, 3);  -- GMR-Computer 5000
INSERT INTO purchase_order_line(purchase_order, article_id, quantity) VALUES (8, 14, 5); -- Porta-bot

INSERT INTO sales_order(customer_id, order_date, eta, total_price, status) VALUES (1, '2026-12-05', '2026-12-12', 4050.00, 'ORDERED');
INSERT INTO sales_order(customer_id, order_date, eta, total_price, status) VALUES (2, '2026-12-05', '2026-12-12', 7448.00, 'ORDERED');
INSERT INTO sales_order(customer_id, order_date, eta, total_price, status) VALUES (3, '2026-12-06', '2026-12-13', 74998.00, 'ORDERED');
INSERT INTO sales_order(customer_id, order_date, eta, total_price, status) VALUES (1, '2026-12-06', '2026-12-13', 2497.00, 'ORDERED');
INSERT INTO sales_order(customer_id, order_date, eta, total_price, status) VALUES (4, '2026-12-07', '2026-12-14', 36998.00, 'ORDERED');
INSERT INTO sales_order(customer_id, order_date, eta, total_price, status) VALUES (1, '2026-12-16', '2026-12-30', 5999.00, 'DELIVERED');

-- Sales Order 1: Customer 1
INSERT INTO sales_order_line(sales_order, article_id, name, quantity, unit_price) VALUES (1, 10, 'Apple 99iFruit', 1, 2000.00);  -- Apple 99iFruit
INSERT INTO sales_order_line(sales_order, article_id, name, quantity, unit_price) VALUES (1, 1, 'Action Bob', 2, 700.00);    -- Action Bob
INSERT INTO sales_order_line(sales_order, article_id, name, quantity, unit_price) VALUES (1, 2, 'World War 5', 1, 650.00);    -- World War 5

    -- Sales Order 2: Customer 2
INSERT INTO sales_order_line(sales_order, article_id, name, quantity, unit_price) VALUES (2, 7, 'Ultra action blender', 1, 800.00);    -- Ultra action blender
INSERT INTO sales_order_line(sales_order, article_id, name, quantity, unit_price) VALUES (2, 9, 'Mega Vacuum home edition', 2, 799.00);    -- Mega Vacuum home edition
INSERT INTO sales_order_line(sales_order, article_id, name, quantity, unit_price) VALUES (2, 8, 'Hurricane air conditioner', 1, 5050.00);   -- Hurricane air conditioner

    -- Sales Order 3: Customer 3
INSERT INTO sales_order_line(sales_order, article_id, name, quantity, unit_price) VALUES (3, 12, 'GMR-Computer 5000', 1, 40000.00); -- GMR-Computer 5000
INSERT INTO sales_order_line(sales_order, article_id, name, quantity, unit_price) VALUES (3, 13, 'Office computer Beige edition', 1, 25000.00); -- Office computer Beige edition
INSERT INTO sales_order_line(sales_order, article_id, name, quantity, unit_price) VALUES (3, 6, 'Benson 2km ultra cable', 2, 4999.00);   -- Benson 2km ultra cable

    -- Sales Order 4: Customer 1
INSERT INTO sales_order_line(sales_order, article_id, name, quantity, unit_price) VALUES (4, 3, 'Labyrinths & Lamiae', 2, 799.00);    -- Labyrinths & Lamiae
INSERT INTO sales_order_line(sales_order, article_id, name, quantity, unit_price) VALUES (4, 4, 'X-treme Dodgeball', 1, 899.00);    -- X-treme Dodgeball

    -- Sales Order 5: Customer 4
INSERT INTO sales_order_line(sales_order, article_id, name, quantity, unit_price) VALUES (5, 5, 'Mjolnir-5000 construction hammer', 1, 3000.00);   -- Mjolnir-5000 construction hammer
INSERT INTO sales_order_line(sales_order, article_id, name, quantity, unit_price) VALUES (5, 14, 'Porta-bot', 1, 30000.00); -- Porta-bot
INSERT INTO sales_order_line(sales_order, article_id, name, quantity, unit_price) VALUES (5, 11, 'Android T-800', 2, 1999.00);  -- Android T-800