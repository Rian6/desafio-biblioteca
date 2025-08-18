import Link from "next/link";

export default function Home() {
  return (
    <div style={{ padding: 40, textAlign: "center" }}>
      <h1>📚 Sistema de Gestão de Biblioteca</h1>

      <div style={{ marginTop: 50, display: "flex", justifyContent: "center", gap: 20 }}>
        <Link href="/livros" style={cardStyle}>
          Livros
        </Link>

        <Link href="/usuarios" style={cardStyle}>
          Usuários
        </Link>

        <Link href="/emprestimos" style={cardStyle}>
          Empréstimos
        </Link>

      </div>
    </div>
  );
}

// Estilo simples para os cards
const cardStyle: React.CSSProperties = {
  display: "inline-block",
  padding: "40px 60px",
  border: "1px solid #ccc",
  borderRadius: 10,
  textDecoration: "none",
  color: "#333",
  fontWeight: "bold",
  fontSize: 20,
  transition: "all 0.2s",
  cursor: "pointer",
};

