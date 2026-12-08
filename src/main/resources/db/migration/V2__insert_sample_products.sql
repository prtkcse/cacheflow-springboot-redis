INSERT INTO products
(sku, name, description, category, price, active, created_at, updated_at)
VALUES
('ELEC-001', 'Wireless Mouse',
 'Ergonomic wireless mouse with adjustable DPI',
 'Electronics', 899.00, TRUE, NOW(6), NOW(6)),

('ELEC-002', 'Mechanical Keyboard',
 'RGB mechanical keyboard with blue switches',
 'Electronics', 2499.00, TRUE, NOW(6), NOW(6)),

('ELEC-003', 'USB-C Hub',
 'Seven-in-one USB-C connectivity hub',
 'Electronics', 1799.00, TRUE, NOW(6), NOW(6)),

('HOME-001', 'Air Fryer',
 'Digital air fryer with adjustable temperature',
 'Home Appliances', 4999.00, TRUE, NOW(6), NOW(6)),

('HOME-002', 'Electric Kettle',
 '1.5 litre stainless steel electric kettle',
 'Home Appliances', 1299.00, TRUE, NOW(6), NOW(6)),

('BOOK-001', 'Clean Code',
 'A handbook of agile software craftsmanship',
 'Books', 599.00, TRUE, NOW(6), NOW(6)),

('BOOK-002', 'Effective Java',
 'Best practices for the Java programming language',
 'Books', 749.00, TRUE, NOW(6), NOW(6)),

('FURN-001', 'Office Chair',
 'Ergonomic office chair with lumbar support',
 'Furniture', 8999.00, TRUE, NOW(6), NOW(6));