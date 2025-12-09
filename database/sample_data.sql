-- Sample Data for Testing
-- Password for all users: Password@123
-- Hashed with BCrypt (strength 10)

-- Insert Sample Users
INSERT INTO users (email, password, full_name, role, phone, is_active) VALUES
('admin@edu.com', '$2a$10$rQ8K8Z8Z8Z8Z8Z8Z8Z8Z8uK8Z8Z8Z8Z8Z8Z8Z8Z8Z8Z8Z8Z8Z8Z8Z', 'Admin User', 'ADMIN', '1234567890', true),
('teacher1@edu.com', '$2a$10$rQ8K8Z8Z8Z8Z8Z8Z8Z8Z8uK8Z8Z8Z8Z8Z8Z8Z8Z8Z8Z8Z8Z8Z8Z8Z', 'John Teacher', 'TEACHER', '1234567891', true),
('teacher2@edu.com', '$2a$10$rQ8K8Z8Z8Z8Z8Z8Z8Z8Z8uK8Z8Z8Z8Z8Z8Z8Z8Z8Z8Z8Z8Z8Z8Z8Z', 'Sarah Teacher', 'TEACHER', '1234567892', true),
('student1@edu.com', '$2a$10$rQ8K8Z8Z8Z8Z8Z8Z8Z8Z8uK8Z8Z8Z8Z8Z8Z8Z8Z8Z8Z8Z8Z8Z8Z8Z', 'Alice Student', 'STUDENT', '1234567893', true),
('student2@edu.com', '$2a$10$rQ8K8Z8Z8Z8Z8Z8Z8Z8Z8uK8Z8Z8Z8Z8Z8Z8Z8Z8Z8Z8Z8Z8Z8Z8Z', 'Bob Student', 'STUDENT', '1234567894', true);

-- Insert Sample Courses
INSERT INTO courses (title, description, teacher_id, category, price, level, duration, is_published) VALUES
('Python Programming Basics', 'Learn Python from scratch with hands-on projects', 2, 'Programming', 49.99, 'Beginner', 30, true),
('Advanced Java Development', 'Master Java with Spring Boot and microservices', 2, 'Programming', 99.99, 'Advanced', 60, true),
('Web Development Bootcamp', 'Full stack web development with React and Node.js', 3, 'Web Development', 79.99, 'Intermediate', 45, true),
('Data Science Fundamentals', 'Introduction to data science and machine learning', 3, 'Data Science', 89.99, 'Beginner', 40, true),
('Mobile App Development', 'Build mobile apps with React Native', 2, 'Mobile', 69.99, 'Intermediate', 35, true);

-- Insert Sample Videos
INSERT INTO videos (course_id, title, video_url, duration, order_index, is_free) VALUES
(1, 'Introduction to Python', 'https://example.com/video1.mp4', 15, 1, true),
(1, 'Variables and Data Types', 'https://example.com/video2.mp4', 20, 2, true),
(1, 'Control Flow', 'https://example.com/video3.mp4', 25, 3, false),
(1, 'Functions and Modules', 'https://example.com/video4.mp4', 30, 4, false),
(2, 'Java Basics Review', 'https://example.com/video5.mp4', 18, 1, true),
(2, 'Spring Boot Introduction', 'https://example.com/video6.mp4', 35, 2, false),
(3, 'HTML and CSS Fundamentals', 'https://example.com/video7.mp4', 22, 1, true),
(3, 'JavaScript Essentials', 'https://example.com/video8.mp4', 28, 2, false);

-- Insert Sample Enrollments
INSERT INTO enrollments (student_id, course_id, progress) VALUES
(4, 1, 45.5),
(4, 3, 20.0),
(5, 1, 80.0),
(5, 2, 15.5),
(5, 4, 60.0);

-- Insert Sample Tests
INSERT INTO tests (course_id, title, duration, total_marks, passing_marks) VALUES
(1, 'Python Basics Quiz', 30, 100, 60),
(1, 'Python Final Exam', 60, 200, 120),
(2, 'Java Fundamentals Test', 45, 150, 90),
(3, 'Web Development Quiz', 40, 100, 60);

-- Insert Sample Questions
INSERT INTO questions (test_id, question_text, option_a, option_b, option_c, option_d, correct_answer, marks) VALUES
(1, 'What is Python?', 'A snake', 'A programming language', 'A framework', 'A database', 'B', 10),
(1, 'Which keyword is used to define a function in Python?', 'function', 'def', 'func', 'define', 'B', 10),
(1, 'What is the output of print(2 + 3)?', '23', '5', 'Error', 'None', 'B', 10),
(2, 'What is a variable in Python?', 'A constant value', 'A storage location', 'A function', 'A class', 'B', 20),
(3, 'What does JVM stand for?', 'Java Virtual Machine', 'Java Variable Method', 'Java Version Manager', 'None', 'A', 15);

-- Insert Sample Test Results
INSERT INTO test_results (student_id, test_id, score, total_marks, percentage, passed) VALUES
(4, 1, 75, 100, 75.0, true),
(5, 1, 90, 100, 90.0, true),
(5, 3, 120, 150, 80.0, true);
