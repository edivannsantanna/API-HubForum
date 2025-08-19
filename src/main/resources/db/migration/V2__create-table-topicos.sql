-- V1__create-table-topicos.sql

CREATE TABLE topicos (
    -- Chave primária
    id BIGINT NOT NULL AUTO_INCREMENT,

    -- Dados principais do tópico
    titulo VARCHAR(255) NOT NULL UNIQUE,
    mensagem TEXT NOT NULL,
    data_criacao DATETIME NOT NULL,
    status VARCHAR(50) NOT NULL,

    -- Campos do Autor (@Embeddable) - Snapshot histórico
    -- Note que os nomes das colunas foram definidos com @AttributeOverride no Java
    autor_id BIGINT NOT NULL,
    autor_nome VARCHAR(100) NOT NULL,

    -- Chave estrangeira para a tabela de cursos
    curso_id BIGINT NOT NULL,

    -- Constraints
    PRIMARY KEY (id),
    CONSTRAINT fk_topicos_curso_id FOREIGN KEY (curso_id) REFERENCES cursos(id)
);