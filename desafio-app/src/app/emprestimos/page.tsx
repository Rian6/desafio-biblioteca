'use client'

import { useEffect, useState } from "react";
import axios from "axios";

type Usuario = { id: number; nome: string };
type Livro = { id: number; titulo: string };
type Status = "EMPRESTADO" | "DEVOLVIDO";

type Emprestimo = {
  id: number;
  usuario: Usuario;
  livro: Livro;
  dataEmprestimo: string;
  dataDevolucao?: string;
  status: Status;
};

const API_USUARIOS = "http://localhost:8080/api/usuarios";
const API_LIVROS = "http://localhost:8080/api/books";
const API_EMPRESTIMOS = "http://localhost:8080/api/emprestimos";

export default function Emprestimos() {
  const [usuarios, setUsuarios] = useState<Usuario[]>([]);
  const [livros, setLivros] = useState<Livro[]>([]);
  const [emprestimos, setEmprestimos] = useState<Emprestimo[]>([]);
  const [formEmprestimo, setFormEmprestimo] = useState<Partial<Emprestimo>>({});

  // Carregar dados
  const carregarUsuarios = async () => {
    const res = await axios.get(API_USUARIOS);
    setUsuarios(res.data.content);
  };

  const carregarLivros = async () => {
    const res = await axios.get(API_LIVROS);
    setLivros(res.data.content);
  };

  const carregarEmprestimos = async () => {
    const res = await axios.get(API_EMPRESTIMOS);
    setEmprestimos(res.data.content);
  };

  useEffect(() => {
    carregarUsuarios();
    carregarLivros();
    carregarEmprestimos();
  }, []);

  // Criar empréstimo
  const criarEmprestimo = async () => {
    if (!formEmprestimo.usuario?.id || !formEmprestimo.livro?.id || !formEmprestimo.dataEmprestimo)
      return alert("Preencha todos os campos!");

    await axios.post(API_EMPRESTIMOS, {
      idUsuario: formEmprestimo.usuario.id,
      idLivro: formEmprestimo.livro.id,
      dataEmprestimo: formEmprestimo.dataEmprestimo,
    });
    setFormEmprestimo({});
    carregarEmprestimos();
  };

  // Devolver livro
  const devolverLivro = async (id: number) => {
    await axios.put(`${API_EMPRESTIMOS}/devolver/${id}`);
    carregarEmprestimos();
  };

  return (
    <div style={{ padding: 20 }}>
      <h1>Gerenciamento de Empréstimos</h1>

      <div style={{ marginTop: 20 }}>
        <h2>Novo Empréstimo</h2>
        <select
          value={formEmprestimo.usuario?.id || ""}
          onChange={(e) =>
            setFormEmprestimo({
              ...formEmprestimo,
              usuario: { id: Number(e.target.value), nome: usuarios.find(u => u.id === Number(e.target.value))?.nome || "" },
            })
          }
        >
          <option value="">Selecione um usuário</option>
          {usuarios.map((u) => (
            <option key={u.id} value={u.id}>{u.nome}</option>
          ))}
        </select>

        <select
          value={formEmprestimo.livro?.id || ""}
          onChange={(e) =>
            setFormEmprestimo({
              ...formEmprestimo,
              livro: { id: Number(e.target.value), titulo: livros.find(l => l.id === Number(e.target.value))?.titulo || "" },
            })
          }
        >
          <option value="">Selecione um livro</option>
          {livros.map((l) => (
            <option key={l.id} value={l.id}>{l.titulo}</option>
          ))}
        </select>

        <input
          type="datetime-local"
          value={formEmprestimo.dataEmprestimo || ""}
          onChange={(e) => setFormEmprestimo({ ...formEmprestimo, dataEmprestimo: e.target.value })}
        />
        <button onClick={criarEmprestimo}>Salvar Empréstimo</button>
      </div>

      <div style={{ marginTop: 20 }}>
        <h2>Empréstimos Cadastrados</h2>
        <table border={1} cellPadding={5}>
          <thead>
            <tr>
              <th>Usuário</th>
              <th>Livro</th>
              <th>Data Empréstimo</th>
              <th>Data Devolução</th>
              <th>Status</th>
              <th>Ações</th>
            </tr>
          </thead>
          <tbody>
            {emprestimos.map((e) => (
              <tr key={e.id}>
                <td>{e.usuario.nome}</td>
                <td>{e.livro.titulo}</td>
                <td>{e.dataEmprestimo.split("T")[0]}</td>
                <td>{e.dataDevolucao ? e.dataDevolucao.split("T")[0] : "-"}</td>
                <td>{e.status}</td>
                <td>
                  {e.status === "EMPRESTADO" && <button onClick={() => devolverLivro(e.id)}>Devolver</button>}
                </td>
              </tr>
            ))}
          </tbody>
        </table>
      </div>
    </div>
  );
}
