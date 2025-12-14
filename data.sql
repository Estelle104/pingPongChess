CREATE DATABASE pingPong;

USE pingPong;

-- CREATE TABLE players (
--     id INT AUTO_INCREMENT PRIMARY KEY,
--     namePlayer VARCHAR(20),
--     idGame INT
-- );

-- CREATE TABLE games (
--     id INT AUTO_INCREMENT PRIMARY KEY,
--     idWinner INT,
--     idLoser INT,
--     scoreWinner INT,
--     scoreLoser INT,
--     dateGame DATETIME DEFAULT CURRENT_TIMESTAMP
-- );

CREATE TABLE pieces(
    id INT AUTO_INCREMENT PRIMARY KEY,
    typePiece VARCHAR(15),
    vie INT,
    width DOUBLE,
    height DOUBLE,
    color VARCHAR(20)
);

INSERT INTO pieces (typePiece, vie, width, height, color) VALUES
-- Pions (4)
('Pion', 1, 40, 40, 'WHITE'),
('Pion', 1, 40, 40, 'WHITE'),
('Pion', 1, 40, 40, 'BLACK'),
('Pion', 1, 40, 40, 'BLACK'),

-- Roi (1)
('Roi', 10, 50, 60, 'WHITE'),

-- Reine (1)
('Reine', 9, 50, 60, 'BLACK'),

-- Tours (2)
('Tour', 5, 45, 55, 'WHITE'),
('Tour', 5, 45, 55, 'BLACK');


-- INSERT INTO typePieces (namePiece, width, height) VALUES
-- ('pion', 10, 50),
-- ('roi', 200, 10),
-- ('reine', 200, 10),
-- ('tour', 100, 10),
-- ('chevalier', 100, 10),
-- ('fou', 100, 10);