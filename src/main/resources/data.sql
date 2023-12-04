-- employees --
INSERT INTO employees (name, role, email, start_date) VALUES
('John Doe', 'Manager', 'john.doe@example.com', '2023-01-01'),
('Jane Smith', 'Developer', 'jane.smith@example.com', '2023-02-15'),
('Bob Johnson', 'Designer', 'bob.johnson@example.com', '2023-03-10'),
('Alice Williams', 'Analyst', 'alice.williams@example.com', '2023-04-05'),
('Charlie Brown', 'Engineer', 'charlie.brown@example.com', '2023-05-20');

-- contacts --
INSERT INTO contacts (name, role, email, phone_number) VALUES
('Ben', 'IT support', 'ben.ben@example.com', '1234567890'),
('Robert Smith', 'Customer Support', 'robert.smith@example.com', '2345678901'),
('Emily Davis', 'Marketing Specialist', 'emily.davis@example.com', '3456789012');

-- items --
INSERT INTO items (title, description, due_date, is_complete,employee_id, contacts_id) VALUES
('Sign Contract', 'Review and sign the new client contract', '2023-06-01 12:00:00', 0, 1, null),
('Training Session', 'Attend the training session on new software', '2023-06-15 10:30:00', 0, 1, null),
('Photo', 'Get photo for ID card', '2023-06-15 10:30:00', 1, 2, null),
('Laptop Setup', 'Set up the new laptop for the team member', '2023-06-20 15:45:00', 0, 1, 1);

-- roles --
insert into roles (role_id, name) values
(1, 'ADMIN'),
(2, 'USER'),
(3, 'TEMP');

-- users --
insert into users (username, password, enabled, role_id) values
('admin','$2a$12$M0lid7vdMoieRAuqnqcfuucSip3Ab6AkSdn.U3oBYhmFSln.wjosq', true, 1),
('ben', '$2a$12$YUXhxY.N25l6sqM/vF1WHuTVlpiFSbCb9ZMg9Do4ugJkObzGmzGpW', true, 2),
('charlotte', '$2a$12$5FEA0jVixyj4ViahxPzyq.vWtIxkLiPFRexdPLrtRVSw6FA7LOcYS', true, 2);


# bcrypt encrypted hash
