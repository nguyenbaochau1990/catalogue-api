INSERT INTO category (id, name) VALUES
  (1, 'Braking'),
  (2, 'Filtration'),
  (3, 'Electrical'),
  (4, 'Lighting');

INSERT INTO product (sku, name, price, stock, category_id) VALUES
  ('BRK-1042', 'Front brake pads',    89.99, 12, 1),
  ('FLT-2071', 'Oil filter',          14.99, 40, 2),
  ('BAT-3310', '12V battery, 650 A', 189.99,  5, 3),
  ('LGT-4520', 'H11 headlight bulb',  24.99,  0, 4),
  ('BRK-5188', 'Rear brake disc',     64.99,  8, 1),
  ('FLT-6093', 'Air filter',          29.99, 22, 2);