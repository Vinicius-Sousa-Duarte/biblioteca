-- 1. Criação do Banco
CREATE DATABASE IF NOT EXISTS biblioteca_escolar;
USE biblioteca_escolar;

-- 2. Tabela Aluno
CREATE TABLE IF NOT EXISTS aluno (
    id INT AUTO_INCREMENT PRIMARY KEY,
    nome VARCHAR(100) NOT NULL,
    matricula VARCHAR(20) NOT NULL,
    turma VARCHAR(20)
);

-- 3. Tabela Livro
CREATE TABLE IF NOT EXISTS livro (
    id INT AUTO_INCREMENT PRIMARY KEY,
    titulo VARCHAR(150) NOT NULL,
    autor VARCHAR(100),
    ano INT,
    quantidade_disponivel INT
);

-- 4. Tabela Emprestimo
CREATE TABLE IF NOT EXISTS emprestimo (
    id INT AUTO_INCREMENT PRIMARY KEY,
    aluno_id INT,
    livro_id INT,
    data_emprestimo DATE,
    data_prevista_devolucao DATE,
    data_devolucao_real DATE,
    FOREIGN KEY (aluno_id) REFERENCES aluno(id),
    FOREIGN KEY (livro_id) REFERENCES livro(id)
);

-- 5. Massa de Dados para Teste (Opcional, mas ajuda muito)
INSERT INTO aluno (nome, matricula, turma) VALUES 
('Vinicius', '12345', 'ADS-4B'),
('Maria Silva', '54321', 'ADS-4B');

INSERT INTO livro (titulo, autor, ano, quantidade_disponivel) VALUES 
('Engenharia de Software', 'Pressman', 2016, 5),
('Clean Code', 'Robert Martin', 2008, 3);