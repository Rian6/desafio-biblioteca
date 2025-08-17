CREATE TABLE emprestimo (
    id INT PRIMARY KEY AUTO_INCREMENT,
    usuario_id INT NOT NULL,
    livro_id INT NOT NULL,
    data_emprestimo DATETIME NOT NULL,
    data_devolucao DATETIME,
    status VARCHAR(50) NOT NULL,
    CONSTRAINT fk_usuario
        FOREIGN KEY (usuario_id)
        REFERENCES usuario(id),
    CONSTRAINT fk_livro
        FOREIGN KEY (livro_id)
        REFERENCES livro(id)
);
