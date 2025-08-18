'use client'

import { useEffect, useState } from "react";
import axios from "axios";

type Usuario = {
  id: number;
  nome: string;
  email: string;
  dataCadastro: string;
  telefone: string;
};

const API_URL = "http://localhost:8080/api/usuarios"; // Ajuste conforme seu backend

export default function Usuarios() {
  const [usuarios, setUsuarios] = useState<Usuario[]>([]);
  const [formUsuario, setFormUsuario] = useState<Partial<Usuario>>({});

  // Carregar usuários
  const carregarUsuarios = async () => {
    const res = await axios.get(API_URL);
    setUsuarios(res.data.content); // paginado
  };

  useEffect(() => {
    carregarUsuarios();
  }, []);

  // Criar ou atualizar usuário
  const salvarUsuario = async () => {
    if (!formUsuario.nome || !formUsuario.email || !formUsuario.dataCadastro || !formUsuario.telefone) {
      return alert("Preencha todos os campos!");
    }

    // Converter para ISO com hora para LocalDateTime
    const dataCadastroISO = new Date(formUsuario.dataCadastro).toISOString();

    const payload = {
      ...formUsuario,
      dataCadastro: dataCadastroISO,
    };

    if (formUsuario.id) {
      await axios.put(`${API_URL}/${formUsuario.id}`, payload);
    } else {
      await axios.post(API_URL, payload);
    }

    setFormUsuario({});
    carregarUsuarios();
  };

  // Deletar usuário
  const deletarUsuario = async (id: number) => {
    await axios.delete(`${API_URL}/${id}`);
    carregarUsuarios();
  };

  return (
    <div style={{ padding: 20 }}>
      <h1>Gerenciamento de Usuários</h1>

      <div style={{ marginTop: 20 }}>
        <h2>Cadastrar / Editar Usuário</h2>
        <input
          type="text"
          placeholder="Nome"
          value={formUsuario.nome || ""}
          onChange={(e) => setFormUsuario({ ...formUsuario, nome: e.target.value })}
        />
        <input
          type="email"
          placeholder="Email"
          value={formUsuario.email || ""}
          onChange={(e) => setFormUsuario({ ...formUsuario, email: e.target.value })}
        />
        <input
          type="date"
          placeholder="Data Cadastro"
          value={formUsuario.dataCadastro ? formUsuario.dataCadastro.split("T")[0] : ""}
          onChange={(e) => setFormUsuario({ ...formUsuario, dataCadastro: e.target.value })}
        />
        <input
          type="text"
          placeholder="Telefone"
          value={formUsuario.telefone || ""}
          onChange={(e) => setFormUsuario({ ...formUsuario, telefone: e.target.value })}
        />
        <button onClick={salvarUsuario}>Salvar</button>
      </div>

      <div style={{ marginTop: 20 }}>
        <h2>Usuários Cadastrados</h2>
        <table border={1} cellPadding={5}>
          <thead>
            <tr>
              <th>Nome</th>
              <th>Email</th>
              <th>Data Cadastro</th>
              <th>Telefone</th>
              <th>Ações</th>
            </tr>
          </thead>
          <tbody>
            {usuarios.map((usuario) => (
              <tr key={usuario.id}>
                <td>{usuario.nome}</td>
                <td>{usuario.email}</td>
                <td>{usuario.dataCadastro ? usuario.dataCadastro.split("T")[0] : "-"}</td>
                <td>{usuario.telefone}</td>
                <td>
                  <button onClick={() => setFormUsuario(usuario)}>Editar</button>
                  <button onClick={() => deletarUsuario(usuario.id)}>Deletar</button>
                </td>
              </tr>
            ))}
          </tbody>
        </table>
      </div>
    </div>
  );
}
