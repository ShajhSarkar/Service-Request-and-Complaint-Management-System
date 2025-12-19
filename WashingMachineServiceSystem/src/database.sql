CREATE DATABASE service_system;
USE service_system;

-- 1. Customer Info (Basic)
CREATE TABLE customers (
    cust_id INT AUTO_INCREMENT PRIMARY KEY,
    name VARCHAR(100) NOT NULL,
    email VARCHAR(100) UNIQUE NOT NULL,
    phone VARCHAR(15),
    address TEXT,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);

-- 2. Washing Machine Info (Basic)
CREATE TABLE washing_machines (
    machine_id INT AUTO_INCREMENT PRIMARY KEY,
    model VARCHAR(100) NOT NULL,
    brand VARCHAR(50),
    capacity DECIMAL(4,1),
    serial_number VARCHAR(50) UNIQUE
);

-- 3. Complaint Types (Basic)
CREATE TABLE complaint_types (
    type_id INT AUTO_INCREMENT PRIMARY KEY,
    problem_desc VARCHAR(200) NOT NULL UNIQUE,
    category VARCHAR(50)
);

-- 4. Technician Info (Basic)
CREATE TABLE technicians (
    tech_id INT AUTO_INCREMENT PRIMARY KEY,
    name VARCHAR(100) NOT NULL,
    phone VARCHAR(15),
    specialization VARCHAR(100),
    experience_years INT
);

-- 5. Customer-Machine Relationship (Join)
CREATE TABLE customer_machines (
    id INT AUTO_INCREMENT PRIMARY KEY,
    cust_id INT,
    machine_id INT,
    purchase_date DATE,
    warranty_until DATE,
    FOREIGN KEY (cust_id) REFERENCES customers(cust_id),
    FOREIGN KEY (machine_id) REFERENCES washing_machines(machine_id),
    UNIQUE(cust_id, machine_id)
);

-- 6. Complaints (Join Table)
CREATE TABLE complaints (
    complaint_id INT AUTO_INCREMENT PRIMARY KEY,
    cust_id INT,
    machine_id INT,
    type_id INT,
    description TEXT,
    status ENUM('Pending', 'Assigned', 'In Progress', 'Resolved') DEFAULT 'Pending',
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    FOREIGN KEY (cust_id) REFERENCES customers(cust_id),
    FOREIGN KEY (machine_id) REFERENCES washing_machines(machine_id),
    FOREIGN KEY (type_id) REFERENCES complaint_types(type_id)
);

-- 7. Service Assignments (Join Table)
CREATE TABLE service_assignments (
    service_id INT AUTO_INCREMENT PRIMARY KEY,
    complaint_id INT,
    tech_id INT,
    assigned_date TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    completed_date TIMESTAMP NULL,
    service_charge DECIMAL(8,2),
    notes TEXT,
    FOREIGN KEY (complaint_id) REFERENCES complaints(complaint_id),
    FOREIGN KEY (tech_id) REFERENCES technicians(tech_id)
);

-- Insert sample data
INSERT INTO customers (name, email, phone, address) VALUES
('Rahul Sharma', 'rahul@email.com', '9876543210', 'Mumbai'),
('Priya Patel', 'priya@email.com', '9876543211', 'Delhi');

INSERT INTO washing_machines (model, brand, capacity, serial_number) VALUES
('WM-2024X', 'LG', 7.5, 'LGWM2024001'),
('TurboWash 8kg', 'Samsung', 8.0, 'SAMTW8001');

INSERT INTO complaint_types (problem_desc, category) VALUES
('Water Leakage from bottom', 'Mechanical'),
('Drum not spinning', 'Mechanical'),
('Machine not starting', 'Electrical');

INSERT INTO technicians (name, phone, specialization, experience_years) VALUES
('Rajesh Singh', '9876543220', 'Motor Specialist', 5),
('Sneha Verma', '9876543221', 'Electronics Expert', 3);

INSERT INTO customer_machines (cust_id, machine_id, purchase_date, warranty_until) VALUES
(1, 1, '2023-01-15', '2026-01-15'),
(2, 2, '2022-11-10', '2025-11-10');