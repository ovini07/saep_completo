create database saep_db;
use saep_db;

CREATE TABLE Fornecedor (
    id_fornecedor INT AUTO_INCREMENT PRIMARY KEY,
    nome VARCHAR(100) NOT NULL,
    telefone VARCHAR(15)
);

CREATE TABLE Material (
    id_material INT AUTO_INCREMENT PRIMARY KEY,
    nome VARCHAR(100) NOT NULL,
    categoria VARCHAR(50),
    quantidade INT NOT NULL,
    unidade_medida VARCHAR(20),
    data_validade DATE
);

CREATE TABLE EntradaEstoque (
    id_entrada INT AUTO_INCREMENT PRIMARY KEY,
    data_entrada DATE NOT NULL,
    quantidade INT NOT NULL,
    id_material INT,
    id_fornecedor INT,
    FOREIGN KEY (id_material) REFERENCES Material(id_material),
    FOREIGN KEY (id_fornecedor) REFERENCES Fornecedor(id_fornecedor)
);

CREATE TABLE SaidaEstoque (
    id_saida INT AUTO_INCREMENT PRIMARY KEY,
    data_saida DATE NOT NULL,
    quantidade INT NOT NULL,
    id_material INT,
    FOREIGN KEY (id_material) REFERENCES Material(id_material)
);

INSERT INTO Fornecedor (nome, telefone) VALUES
('Construmax LTDA', '11987654321'),
('Materiais Silva', '11996543210'),
('Casa do Pedreiro', '11991234567');

INSERT INTO Material (nome, categoria, quantidade, unidade_medida, data_validade) VALUES
('Cimento CP-II', 'Cimento', 100, 'saco', '2026-05-10'),
('Tinta Acrílica Branca', 'Tinta', 50, 'litro', '2025-12-20'),
('Argamassa AC-II', 'Argamassa', 80, 'kg', '2025-10-15');

INSERT INTO EntradaEstoque (data_entrada, quantidade, id_material, id_fornecedor) VALUES
('2025-11-01', 40, 1, 1),
('2025-11-05', 30, 2, 2),
('2025-11-10', 50, 3, 3);

INSERT INTO SaidaEstoque (data_saida, quantidade, id_material) VALUES
('2025-11-11', 10, 1),
('2025-11-12', 5, 2),
('2025-11-13', 8, 3);
