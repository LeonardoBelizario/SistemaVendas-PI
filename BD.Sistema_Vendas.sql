CREATE USER IF NOT EXISTS 'aluno_pi'@'localhost' IDENTIFIED BY '1234';
GRANT ALL PRIVILEGES ON sistema_vendas.* TO 'aluno_pi'@'localhost';
FLUSH PRIVILEGES;


CREATE DATABASE IF NOT EXISTS sistema_vendas;
USE sistema_vendas;

CREATE TABLE cliente (
    id INT AUTO_INCREMENT PRIMARY KEY,
    nome VARCHAR(100) NOT NULL,
    cpf VARCHAR(14) NOT NULL UNIQUE,
    telefone VARCHAR(20)
);

CREATE TABLE produto (
    id INT AUTO_INCREMENT PRIMARY KEY,
    nome VARCHAR(100) NOT NULL,
    preco DECIMAL(10, 2) NOT NULL,
    qtd_estoque INT NOT NULL
);

CREATE TABLE venda (
    id INT AUTO_INCREMENT PRIMARY KEY,
    data_venda DATE NOT NULL,
    cliente_id INT NOT NULL,
    produto_id INT NOT NULL,
    quantidade INT NOT NULL,
    valor_total DECIMAL(10, 2) NOT NULL,
    FOREIGN KEY (cliente_id) REFERENCES cliente(id),
    FOREIGN KEY (produto_id) REFERENCES produto(id)
);

-- Dados iniciais para teste 
INSERT INTO cliente (nome, cpf, telefone) VALUES 
('Carlos Souza', '111.222.333-44', '(19) 98888-7777'),
('Mariana Lima', '555.666.777-88', '(19) 97777-6666');

INSERT INTO produto (nome, preco, qtd_estoque) VALUES 
('Mouse sem Fio', 85.00, 15),
('Teclado Mecânico', 250.00, 10),
('Monitor 24 Polegadas', 890.00, 5);


USE sistema_vendas;
SELECT * FROM produto;
SELECT * FROM cliente;
SELECT * FROM venda;

