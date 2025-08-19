-- V3__create-table-usuarios.sql

CREATE TABLE usuarios (
    -- Chave primária auto-incremental
    id BIGINT NOT NULL AUTO_INCREMENT,

    -- Login do usuário, deve ser único e obrigatório
    email VARCHAR(100) NOT NULL UNIQUE,

    -- Senha do usuário. Armazenará o hash da senha, não a senha em texto plano.
    senha VARCHAR(255) NOT NULL,

    -- Define a chave primária da tabela
    PRIMARY KEY (id)
);