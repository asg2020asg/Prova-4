package controller;

import dao.TarefasDao;
import dao.ProjetoDao;
import model.Tarefa;
import java.sql.SQLException;

public class TarefaController {
    private TarefasDao tarefasDao = new TarefasDao();
    private ProjetoDao projetoDao = new ProjetoDao();

    public String cadastrarTarefa(String titulo, String responsavel, String prioridade, int projetoId) {

        try {
            if (tarefasDao.existeTituloNoProjeto(titulo, projetoId)) {
                return "Já existe uma tarefa com este titulo neste projeto";
            }

            Tarefa tarefa = new Tarefa(0, titulo, responsavel, prioridade, projetoId);
            tarefasDao.cadastrar(tarefa);
            return "Tarefa cadastrada com sucesso!";

        } catch (SQLException e) {
            return "Erro ao acessar o banco de dados: " + e.getMessage();
        }
    }

    public String excluirTarefa(int id) {
        try {
            tarefasDao.excluir(id);
            return "Tarefa excluída com sucesso!";
        } catch (SQLException e) {
            return "Erro ao excluir a tarefa: " + e.getMessage();
        }
    }
}