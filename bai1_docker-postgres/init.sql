CREATE TABLE users (
    id SERIAL PRIMARY KEY,
    name TEXT,
    email TEXT
);

INSERT INTO users (name, email) VALUES
('An', 'an@gmail.com'),
('Binh', 'binh@gmail.com'),
('Cuong', 'cuong@gmail.com');