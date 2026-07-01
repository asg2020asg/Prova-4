CREATE DATABASE IF NOT EXISTS gerenciamento_software;
USE gerenciamento_software;


CREATE TABLE IF NOT EXISTS projeto (
    id INT PRIMARY KEY AUTO_INCREMENT,
    nome VARCHAR(255) NOT NULL UNIQUE,
    cliente VARCHAR(255) NOT NULL,
    prazo VARCHAR(50) NOT NULL
);


CREATE TABLE IF NOT EXISTS tarefa (
    id INT PRIMARY KEY AUTO_INCREMENT,
    titulo VARCHAR(255) NOT NULL,
    responsavel VARCHAR(255) NOT NULL,
    prioridade VARCHAR(50) NOT NULL,
    projeto_id INT NOT NULL,
    FOREIGN KEY (projeto_id) REFERENCES projeto(id),
    UNIQUE KEY (titulo, projeto_id)
);