package controller;

import dao.ProjetoDao;
import model.Projeto;
import java.sql.SQLException;

public class ProjetoController {
    private ProjetoDao dao = new ProjetoDao();

    public String cadastrarProjeto(String nome, String cliente, String prazo) {

        try {
            if (dao.existePorNome(nome)) {
                return "Já existe um projeto com este nome.";
            }

            Projeto projeto = new Projeto(0, nome, cliente, prazo);
            dao.cadastrar(projeto);
            return "Projeto cadastrado com sucesso!";

        } catch (SQLException e) {
            return "Erro ao acessar o banco de dados: " + e.getMessage();
        }
    }

    public String excluirProjeto(int id) {
        try {
            if (dao.temTarefasAssociadas(id)) {
                return "não é possivel excluir o projeto. Existem tarefas vinculadas a ele.";
            }

            dao.excluir(id);
            return "Projeto excluído com sucesso!";
        } catch (SQLException e) {
            return "Erro ao excluir o projeto: " + e.getMessage();
        }
    }
}