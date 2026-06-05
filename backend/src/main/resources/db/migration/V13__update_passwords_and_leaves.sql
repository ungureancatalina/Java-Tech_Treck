-- Update passwords to match usernames (admin -> admin, employee -> employee, user -> user)
-- Hashes generated for cost 10
UPDATE users 
SET password = '$2a$10$9jXyRyC1RzK7Lvxjy7CYzuTqjkhzbBJtk5gdLSAATha2PwHX4VDby' 
WHERE username = 'admin@krumpi.ro';

UPDATE users 
SET password = '$2a$10$cXAs6gq4ZkTMVt82sB3Fse21mZVjzhaegJpOIX6tdhBGHg/ka3laK' 
WHERE username = 'employee@krumpi.ro';

UPDATE users 
SET password = '$2a$10$mK9YeCYbZ8TuxouNzm8VIOZub98wCDV943hLX65yVPqX3PMxgMyse' 
WHERE username = 'user@krumpi.ro';

-- Add reason field to leave_request for better management
ALTER TABLE leave_request 
ADD COLUMN IF NOT EXISTS reason TEXT;

-- Add a type field for different kinds of leave
ALTER TABLE leave_request 
ADD COLUMN IF NOT EXISTS leave_type VARCHAR(50) DEFAULT 'VACATION';
