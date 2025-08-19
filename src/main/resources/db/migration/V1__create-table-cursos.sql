-- V1__create-table-cursos.sql

CREATE TABLE cursos (
    -- Chave primária auto-incremental
    id BIGINT NOT NULL AUTO_INCREMENT,

    -- Nome do curso, deve ser obrigatório e único para evitar duplicidade
    nome VARCHAR(100) NOT NULL UNIQUE,

    -- Categoria do curso, também obrigatória
    categoria VARCHAR(100) NOT NULL,

    -- Define a chave primária da tabela
    PRIMARY KEY (id)
);