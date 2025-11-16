-- data.sql - Initial data loaded on application startup
-- This file is automatically executed by Spring Boot

-- Insert sample students
INSERT INTO students (first_name, last_name, email, age, created_at, updated_at)
VALUES
    ('Alice', 'Johnson', 'alice.johnson@example.com', 20, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP),
    ('Bob', 'Smith', 'bob.smith@example.com', 22, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP),
    ('Charlie', 'Brown', 'charlie.brown@example.com', 19, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP),
    ('Diana', 'Davis', 'diana.davis@example.com', 21, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP),
    ('Eve', 'Wilson', 'eve.wilson@example.com', 23, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP);

-- Note: ID is auto-generated, so we don't specify it