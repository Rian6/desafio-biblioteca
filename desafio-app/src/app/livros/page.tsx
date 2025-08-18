'use client'


import { useEffect, useState } from "react";
import axios from "axios";

type Livro = {
  id: number;
  titulo: string;
  autor: string;
  isbn: string;
  dataPublicacao: string;
  categoria: string;
  isRecomendado: boolean;
};

type LivroGoogleBooks = {
  id: string;
  titulo: string;
  autor: string;
  dataPublicacao: string;
  isbn: string;
  categoria: string;
};

const API_URL = "http://localhost:8080/api/books"; // Ajuste conforme seu backend

export default function Livros() {
  const [livros, setLivros] = useState<Livro[]>([]);
  const [googleBooks, setGoogleBooks] = useState<LivroGoogleBooks[]>([]);
  const [buscaTitulo, setBuscaTitulo] = useState("");
  const [formLivro, setFormLivro] = useState<Partial<Livro>>({});

  // Carregar livros
  const carregarLivros = async () => {
    const res = await axios.get(API_URL);
    setLivros(res.data.content); // paginado
  };

  useEffect(() => {
    carregarLivros();
  }, []);

  // Criar ou atualizar livro
  const salvarLivro = async () => {
    if (formLivro.id) {
      await axios.put(`${API_URL}/${formLivro.id}`, formLivro);
    } else {
      await axios.post(API_URL, formLivro);
    }
    setFormLivro({});
    carregarLivros();
  };

  // Deletar livro
  const deletarLivro = async (id: number) => {
    await axios.delete(`${API_URL}/${id}`);
    carregarLivros();
  };

  // Buscar livros no Google Books
  const buscarGoogleBooks = async () => {
    if (!buscaTitulo) return;
    const res = await axios.get(`${API_URL}/google-books?titulo=${buscaTitulo}`);
    setGoogleBooks(res.data);
  };

  // Adicionar livro do Google Books à biblioteca
  const adicionarGoogleBook = async (livro: LivroGoogleBooks) => {
    await axios.post(API_URL, {
      titulo: livro.titulo,
      autor: livro.autor,
      isbn: livro.isbn,
      dataPublicacao: livro.dataPublicacao,
      categoria: livro.categoria,
    });
    carregarLivros();
  };

  return (
    <div style={{ padding: 20 }}>
      <h1>Gerenciamento de Livros</h1>

      <div style={{ marginTop: 20 }}>
        <h2>Cadastrar / Editar Livro</h2>
        <input
          placeholder="Título"
          value={formLivro.titulo || ""}
          onChange={(e) => setFormLivro({ ...formLivro, titulo: e.target.value })}
        />
        <input
          placeholder="Autor"
          value={formLivro.autor || ""}
          onChange={(e) => setFormLivro({ ...formLivro, autor: e.target.value })}
        />
        <input
          placeholder="ISBN"
          value={formLivro.isbn || ""}
          onChange={(e) => setFormLivro({ ...formLivro, isbn: e.target.value })}
        />
        <input
          placeholder="Data Publicação (YYYY-MM-DD)"
          value={formLivro.dataPublicacao?.split("T")[0] || ""}
          onChange={(e) => setFormLivro({ ...formLivro, dataPublicacao: e.target.value })}
        />
        <input
          placeholder="Categoria"
          value={formLivro.categoria || ""}
          onChange={(e) => setFormLivro({ ...formLivro, categoria: e.target.value })}
        />
        <button onClick={salvarLivro}>Salvar</button>
      </div>

      <div style={{ marginTop: 20 }}>
        <h2>Livros na Biblioteca</h2>
        <table border={1} cellPadding={5}>
          <thead>
            <tr>
              <th>Título</th>
              <th>Autor</th>
              <th>ISBN</th>
              <th>Data Publicação</th>
              <th>Categoria</th>
              <th>Ações</th>
            </tr>
          </thead>
          <tbody>
            {livros.map((livro) => (
              <tr key={livro.id}>
                <td>{livro.titulo}</td>
                <td>{livro.autor}</td>
                <td>{livro.isbn}</td>
                <td>
                  {livro.dataPublicacao
                    ? new Date(livro.dataPublicacao).toLocaleDateString()
                    : "-"}
                </td>                
                <td>{livro.categoria}</td>
                <td>
                  <button onClick={() => setFormLivro(livro)}>Editar</button>
                  <button onClick={() => deletarLivro(livro.id)}>Deletar</button>
                </td>
              </tr>
            ))}
          </tbody>
        </table>
      </div>

      <div style={{ marginTop: 20 }}>
        <h2>Buscar Livros no Google Books</h2>
        <input
          placeholder="Título"
          value={buscaTitulo}
          onChange={(e) => setBuscaTitulo(e.target.value)}
        />
        <button onClick={buscarGoogleBooks}>Buscar</button>

        <ul>
          {googleBooks.map((livro) => (
            <li key={livro.id}>
              {livro.titulo} - {livro.autor}{" "}
              <button onClick={() => adicionarGoogleBook(livro)}>Adicionar</button>
            </li>
          ))}
        </ul>
      </div>
    </div>
  );
}
