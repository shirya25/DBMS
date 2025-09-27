-- =====================================================================
-- 1. DATABASE CREATION
-- =====================================================================
-- First, drop the database if it already exists to ensure a clean setup
DROP DATABASE IF EXISTS library_db;

-- Create the database with default character set for compatibility
CREATE DATABASE library_db;

-- Switch to the newly created database
USE library_db;


-- =====================================================================
-- 2. TABLE CREATION
-- =====================================================================

-- Represents the librarians who can log in and manage the system
CREATE TABLE librarian (
    librarian_id INT AUTO_INCREMENT PRIMARY KEY,
    username VARCHAR(50) NOT NULL UNIQUE,
    password VARCHAR(255) NOT NULL, -- In a real app, use a hashed password!
    role VARCHAR(20) DEFAULT 'librarian'
);

-- Stores student information
CREATE TABLE students (
    student_id INT AUTO_INCREMENT PRIMARY KEY,
    roll_no VARCHAR(20) NOT NULL UNIQUE,
    name VARCHAR(100) NOT NULL,
    email VARCHAR(100) UNIQUE,
    department VARCHAR(100),
    birthdate DATE,
    address TEXT
);

-- Stores unique author names
CREATE TABLE authors (
    author_id INT AUTO_INCREMENT PRIMARY KEY,
    name VARCHAR(100) NOT NULL UNIQUE
);

-- Stores unique publisher names
CREATE TABLE publishers (
    publisher_id INT AUTO_INCREMENT PRIMARY KEY,
    name VARCHAR(100) NOT NULL UNIQUE
);

-- Stores unique book categories
CREATE TABLE categories (
    category_id INT AUTO_INCREMENT PRIMARY KEY,
    name VARCHAR(100) NOT NULL UNIQUE
);

-- The main table for books, linking to publishers and categories
CREATE TABLE books (
    book_id INT AUTO_INCREMENT PRIMARY KEY,
    title VARCHAR(255) NOT NULL,
    publisher_id INT,
    category_id INT,
    total_copies INT NOT NULL DEFAULT 1,
    available_copies INT NOT NULL DEFAULT 1,
    FOREIGN KEY (publisher_id) REFERENCES publishers(publisher_id),
    FOREIGN KEY (category_id) REFERENCES categories(category_id)
);

-- A junction table to handle the many-to-many relationship between books and authors
CREATE TABLE book_authors (
    book_id INT,
    author_id INT,
    PRIMARY KEY (book_id, author_id),
    FOREIGN KEY (book_id) REFERENCES books(book_id),
    FOREIGN KEY (author_id) REFERENCES authors(author_id)
);

-- Tracks which student has borrowed which book
CREATE TABLE borrow (
    borrow_id INT AUTO_INCREMENT PRIMARY KEY,
    student_id INT,
    book_id INT,
    borrow_date DATE NOT NULL,
    return_date DATE,
    status VARCHAR(20) DEFAULT 'Borrowed', -- e.g., "Borrowed", "Returned"
    FOREIGN KEY (student_id) REFERENCES students(student_id),
    FOREIGN KEY (book_id) REFERENCES books(book_id)
);

-- Stores information about fines related to overdue borrows
CREATE TABLE fines (
    fine_id INT AUTO_INCREMENT PRIMARY KEY,
    borrow_id INT,
    amount DECIMAL(10, 2) NOT NULL,
    paid BOOLEAN DEFAULT FALSE, -- Use BOOLEAN for true/false
    FOREIGN KEY (borrow_id) REFERENCES borrow(borrow_id)
);


-- =====================================================================
-- 3. SAMPLE DATA INSERTION
-- =====================================================================

-- Insert a default librarian for logging in
-- (Username: admin, Password: password123)
INSERT INTO librarian (username, password, role) VALUES
('shri', '1234', 'admin');

INSERT INTO librarian (username, password, role) VALUES
('saumya', '1234', 'admin');

INSERT INTO librarian (username, password, role) VALUES
('pratiksha', '1234', 'admin');

INSERT INTO librarian (username, password, role) VALUES
('dhanashree', '1234', 'admin');

-- Insert some sample students

INSERT INTO students (roll_no, name, email, department, birthdate, address) VALUES
('3061', 'Pratiksha Chavan', 'pratiksha@gmail.com', 'Computer Science', '2005-05-15', 'Pune'),
('3062', 'Saumya Chavan', 'saumya@gmail.com', 'Computer Science', '2005-08-22', 'Pune'),
('3063', 'Dhanashree', 'dhanashree@gmail.com', 'Computer Science', '2005-05-15', 'Pune'),
('3064', 'Shrinidhi Upadhye', 'shrinidhiupadhye@gmail.com', 'Computer Science', '2005-02-05', 'Pune');

-- Insert some sample authors, publishers, and categories
INSERT INTO authors (name) VALUES ('J.K. Rowling'), ('J.R.R. Tolkien'), ('George Orwell');
INSERT INTO publishers (name) VALUES ('Bloomsbury'), ('Allen & Unwin'), ('Secker & Warburg');
INSERT INTO categories (name) VALUES ('Fantasy'), ('Dystopian');

-- Insert some sample books
-- Book 1: Harry Potter (Fantasy, Bloomsbury, J.K. Rowling)
INSERT INTO books (title, publisher_id, category_id, total_copies, available_copies) VALUES
('Harry Potter and the Sorcerer''s Stone', 1, 1, 5, 5);
SET @harry_potter_id = LAST_INSERT_ID();
INSERT INTO book_authors (book_id, author_id) VALUES (@harry_potter_id, 1);

-- Book 2: The Hobbit (Fantasy, Allen & Unwin, J.R.R. Tolkien)
INSERT INTO books (title, publisher_id, category_id, total_copies, available_copies) VALUES
('The Hobbit', 2, 1, 3, 2);
SET @hobbit_id = LAST_INSERT_ID();
INSERT INTO book_authors (book_id, author_id) VALUES (@hobbit_id, 2);

-- Book 3: 1984 (Dystopian, Secker & Warburg, George Orwell)
INSERT INTO books (title, publisher_id, category_id, total_copies, available_copies) VALUES
('1984', 3, 2, 4, 4);
SET @orwell_id = LAST_INSERT_ID();
INSERT INTO book_authors (book_id, author_id) VALUES (@orwell_id, 3);

-- Insert a sample borrow record and a fine
-- Alice borrows "The Hobbit"
INSERT INTO borrow (student_id, book_id, borrow_date, return_date, status) VALUES
(3, 2, '2024-03-10', NULL, 'Borrowed');
SET @borrow_id = LAST_INSERT_ID();

-- Add a fine for this borrow record
INSERT INTO fines (borrow_id, amount, paid) VALUES
(@borrow_id, 25.50, FALSE);

-- Bob borrows and returns "1984"
INSERT INTO borrow (student_id, book_id, borrow_date, return_date, status) VALUES
(2, 3, '2024-04-01', '2024-04-15', 'Returned');


-- =====================================================================
-- 4. END OF SCRIPT
-- =====================================================================