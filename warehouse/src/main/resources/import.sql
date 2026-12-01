INSERT INTO category(name) VALUES ('Games');
INSERT INTO category(name) VALUES ('Electronics');
INSERT INTO category(name) VALUES ('Home appliances');
INSERT INTO category(name) VALUES ('Cellphones');
INSERT INTO category(name) VALUES ('Computers');

INSERT INTO sub_category(category_id, name) VALUES (1,'Action');
INSERT INTO sub_category(category_id, name) VALUES (1,'Strategy');
INSERT INTO sub_category(category_id, name) VALUES (1, 'Roleplaying');
INSERT INTO sub_category(category_id, name) VALUES (1, 'Sports');
INSERT INTO sub_category(category_id, name) VALUES (2, 'Construction tools');
INSERT INTO sub_category(category_id, name) VALUES (2, 'Cables');
INSERT INTO sub_category(category_id, name) VALUES (2, 'Kitchen machines');
INSERT INTO sub_category(category_id, name) VALUES (3, 'Air conditioners');
INSERT INTO sub_category(category_id, name) VALUES (3, 'Vacuum cleaners');
INSERT INTO sub_category(category_id, name) VALUES (4, 'Apple');
INSERT INTO sub_category(category_id, name) VALUES (4, 'Android');
INSERT INTO sub_category(category_id, name) VALUES (5, 'Gaming computers');
INSERT INTO sub_category(category_id, name) VALUES (5, 'Work computers');
INSERT INTO sub_category(category_id, name) VALUES (5, 'Laptops');

INSERT INTO shelf(capacity, space, location, available) VALUES (100, 50, 'Warehouse 1', 1);
INSERT INTO shelf(capacity, space, location, available) VALUES (150, 20, 'Warehouse 1', 1);
INSERT INTO shelf(capacity, space, location, available) VALUES (80, 10, 'Warehouse 2', 1);
INSERT INTO shelf(capacity, space, location, available) VALUES (300, 40, 'Warehouse 3', 1);
INSERT INTO shelf(capacity, space, location, available) VALUES (50, 0, 'Warehouse 4', 0);
