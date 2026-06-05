-- V14 Seed Data for all tables

-- 1. Insert more Employees (IDs will be auto-generated, but we can use specific IDs for testing if we reset sequence)
-- Reset sequences to ensure we don't have gaps if we want to refer to specific IDs, or just use subqueries.
-- We'll assume sequences are active.

INSERT INTO employee (first_name, last_name, role, total_leave_days, used_leave_days)
VALUES 
    ('Michael', 'Scott', 'MANAGER', 30, 5),
    ('Dwight', 'Schrute', 'SUPERVISOR', 25, 2),
    ('Jim', 'Halpert', 'STAFF', 21, 0),
    ('Pam', 'Beesly', 'STAFF', 21, 3);

-- 2. Insert more Users and link some to the new employees
-- Passwords: admin/employee/user (using hashes from previous step)
INSERT INTO users (username, password, role, managed_by_employee_id)
VALUES 
    ('admin2@krumpi.ro', '$2a$10$9jXyRyC1RzK7Lvxjy7CYzuTqjkhzbBJtk5gdLSAATha2PwHX4VDby', 'ADMIN', NULL),
    ('worker1@krumpi.ro', '$2a$10$cXAs6gq4ZkTMVt82sB3Fse21mZVjzhaegJpOIX6tdhBGHg/ka3laK', 'EMPLOYEE', NULL),
    ('worker2@krumpi.ro', '$2a$10$cXAs6gq4ZkTMVt82sB3Fse21mZVjzhaegJpOIX6tdhBGHg/ka3laK', 'EMPLOYEE', NULL),
    ('client1@krumpi.ro', '$2a$10$mK9YeCYbZ8TuxouNzm8VIOZub98wCDV943hLX65yVPqX3PMxgMyse', 'USER', 1), -- Managed by John Doe (from V6, ID 1)
    ('client2@krumpi.ro', '$2a$10$mK9YeCYbZ8TuxouNzm8VIOZub98wCDV943hLX65yVPqX3PMxgMyse', 'USER', 2), -- Managed by Jane Smith (from V6, ID 2)
    ('client3@krumpi.ro', '$2a$10$mK9YeCYbZ8TuxouNzm8VIOZub98wCDV943hLX65yVPqX3PMxgMyse', 'USER', NULL);

-- 3. Insert more Products
INSERT INTO product (name, type, unit_of_measure, quantity, owner_username)
VALUES 
    ('Tomato Sauce', 'SEMI_READY', 'l', 100, 'admin@krumpi.ro'),
    ('Wheat Flour', 'RAW_MATERIAL', 'kg', 500, 'admin@krumpi.ro'),
    ('Olive Oil', 'RAW_MATERIAL', 'l', 50, 'admin@krumpi.ro'),
    ('Mozzarella', 'RAW_MATERIAL', 'kg', 40, 'admin@krumpi.ro'),
    ('Pepperoni', 'RAW_MATERIAL', 'kg', 20, 'admin@krumpi.ro');

-- 4. Insert Stock Entries
INSERT INTO stock_entry (product_id, quantity)
SELECT id, quantity FROM product WHERE name IN ('Tomato Sauce', 'Wheat Flour', 'Olive Oil');

-- 5. Insert Orders
INSERT INTO orders (customer_name, creation_date, status, responsible_employee_id)
VALUES 
    ('Pizza Hut', now() - interval '2 days', 'CONFIRMED', 1),
    ('Dominos', now() - interval '1 day', 'DELIVERED', 2),
    ('Local Bistro', now(), 'PENDING', 3);

-- 6. Insert Order Items
INSERT INTO order_item (order_id, product_id, quantity, unit_price)
VALUES 
    (4, 6, 10, 5.5), -- Pizza Hut bought Tomato Sauce
    (4, 7, 50, 2.0), -- Pizza Hut bought Wheat Flour
    (5, 8, 5, 12.0),  -- Dominos bought Olive Oil
    (6, 9, 10, 15.0); -- Local Bistro bought Mozzarella

-- 7. Insert Leave Requests
INSERT INTO leave_request (employee_id, start_date, end_date, requested_days, status, reason, leave_type)
VALUES 
    (1, CURRENT_DATE + interval '10 days', CURRENT_DATE + interval '15 days', 6, 'PENDING', 'Holiday trip', 'VACATION'),
    (2, CURRENT_DATE + interval '2 days', CURRENT_DATE + interval '3 days', 2, 'APPROVED', 'Doctor appointment', 'SICK_LEAVE'),
    (3, CURRENT_DATE - interval '5 days', CURRENT_DATE - interval '1 day', 5, 'COMPLETED', 'Family event', 'VACATION');

-- 8. Insert Account Requests
INSERT INTO account_request (first_name, last_name, email, status, assigned_role)
VALUES 
    ('Kevin', 'Malone', 'kevin@chili.com', 'PENDING', 'USER'),
    ('Angela', 'Martin', 'angela@cats.com', 'APPROVED', 'EMPLOYEE'),
    ('Oscar', 'Martinez', 'oscar@accounting.com', 'REJECTED', 'USER');
