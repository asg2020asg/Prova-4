package dao;

import util.Conexao;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import model.Projeto;

public class ProjetoDao {

    public void cadastrar(Projeto projeto) throws SQLException {
        String sql = "INSERT INTO projeto (nome, cliente, prazo) VALUES (?, ?, ?)";
        try (Connection conn = Conexao.getConexao();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, projeto.getNome());
            stmt.setString(2, projeto.getCliente());
            stmt.setString(3, projeto.getPrazo());
            stmt.executeUpdate();
        }
    }

    public void excluir(int id) throws SQLException {
        String sql = "DELETE FROM projeto WHERE id = ?";
        try (Connection conn = Conexao.getConexao();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, id);
            stmt.executeUpdate();
        }
    }

    public boolean existePorNome(String nome) throws SQLException {
        String sql = "SELECT COUNT(*) FROM projeto WHERE nome = ?";
        try (Connection conn = Conexao.getConexao();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, nome);
            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    return rs.getInt(1) > 0;
                }
            }
        }
        return false;
    }

    public boolean temTarefasAssociadas(int id) throws SQLException {
        String sql = "SELECT COUNT(*) FROM tarefa WHERE projeto_id = ?";
        try (Connection conn = Conexao.getConexao();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, id);
            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    return rs.getInt(1) > 0;
                }
            }
        }
        return false;
    }


    public List<Projeto> listarTodos() throws SQLException {
        List<Projeto> projetos = new ArrayList<>();
        String sql = "SELECT id, nome FROM projeto ORDER BY nome";

        try (Connection conn = Conexao.getConexao();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {

            while (rs.next()) {
                Projeto p = new Projeto(rs.getInt("id"), rs.getString("nome"), "", "");
                projetos.add(p);
            }
        }
        return projetos;
    }
}