
-- Insert Departments
INSERT INTO department (id, name, location) 
VALUES (1, 'Human Resources', 'Building A');

INSERT INTO department (id, name, location) 
VALUES (2, 'Engineering', 'Building B');


-- Insert Employees
INSERT INTO employee (id, name, email, position, salary, department_id)
VALUES (1, 'Alice Smith', 'alice.smith@example.com', 'Recruiter', 60000, 1);

INSERT INTO employee (id, name, email, position, salary, department_id)
VALUES (2, 'Charlie Brown', 'charlie.brown@example.com', 'HR Assistant', 40000, 1);

INSERT INTO employee (id, name, email, position, salary, department_id)
VALUES (3, 'Bob Johnson', 'bob.johnson@example.com', 'Software Engineer', 80000, 2);

INSERT INTO employee (id, name, email, position, salary, department_id)
VALUES (4, 'Diana Prince', 'diana.prince@example.com', 'System Architect', 90000, 2);
