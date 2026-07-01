package dao;

import model.Projeto;
import util.Conexao;
import java.sql.*;
import model.Tarefa;

public class TarefasDao {
    public void cadastrar(Tarefa tarefa) throws SQLException {
        String sql = "INSERT INTO tarefa (titulo, responsavel, prioridade, projeto_id) VALUES (?, ?, ?, ?)";
        try (Connection conn = Conexao.getConexao();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, tarefa.getTitulo());
            stmt.setString(2, tarefa.getResponsavel());
            stmt.setString(3, tarefa.getPrioridade());
            stmt.setInt(4, tarefa.getProjetoId());
            stmt.executeUpdate();
        }
    }

    public void excluir(int id) throws SQLException {
        String sql = "DELETE FROM tarefa WHERE id = ?";
        try (Connection conn = Conexao.getConexao();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, id);
            stmt.executeUpdate();
        }
    }

    public boolean existeTituloNoProjeto(String titulo, int projetoId) throws SQLException {
        String sql = "SELECT COUNT(*) FROM tarefa WHERE titulo = ? AND projeto_id = ?";
        try (Connection conn = Conexao.getConexao();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, titulo);
            stmt.setInt(2, projetoId);
            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    return rs.getInt(1) > 0;
                }
            }
        }
        return false;
    }
}
