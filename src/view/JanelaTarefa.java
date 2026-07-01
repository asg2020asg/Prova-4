package view;

import controller.TarefaController;
import dao.ProjetoDao;
import model.Projeto;
import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.*;

public class JanelaTarefa extends JFrame {
    private TarefaController controller = new TarefaController();
    private ProjetoDao projetoDao = new ProjetoDao();
    private JTextField txtId, txtTitulo, txtResponsavel;
    private JComboBox<String> abaPrioridade, abaProjeto;
    private JButton botaoSalvar, botaoExcluir;
    private JTextArea txtResultado;

    public JanelaTarefa() {
        setTitle("Gerenciamento de Tarefas");
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setSize(600, 450);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout(10, 10));

        JPanel panelCentro = criarPanelCentro();
        JPanel panelNorte = criarPanelNorte();
        JPanel panelSul = criarPanelSul();

        add(panelNorte, BorderLayout.NORTH);
        add(panelCentro, BorderLayout.CENTER);
        add(panelSul, BorderLayout.SOUTH);

        setVisible(true);
    }

    private JPanel criarPanelNorte() {
        JPanel panel = new JPanel(new GridLayout(5, 2, 10, 10));
        panel.setBorder(BorderFactory.createTitledBorder("Cadastro de Tarefa"));
        panel.setBackground(new Color(240, 240, 240));

        panel.add(new JLabel("ID (para excluir):"));
        txtId = new JTextField();
        panel.add(txtId);

        panel.add(new JLabel("Título:"));
        txtTitulo = new JTextField();
        panel.add(txtTitulo);

        panel.add(new JLabel("Responsável:"));
        txtResponsavel = new JTextField();
        panel.add(txtResponsavel);

        panel.add(new JLabel("Prioridade:"));
        abaPrioridade = new JComboBox<>(new String[]{"Baixa", "Média", "Alta"});
        panel.add(abaPrioridade);

        panel.add(new JLabel("Projeto:"));
        abaProjeto = new JComboBox<>();
        carregarProjetos();
        panel.add(abaProjeto);

        return panel;
    }

    private JPanel criarPanelCentro() {
        JPanel panel = new JPanel(new BorderLayout(10, 10));
        panel.setBorder(BorderFactory.createTitledBorder("Resultado"));

        txtResultado = new JTextArea();
        txtResultado.setEditable(false);
        txtResultado.setLineWrap(true);
        txtResultado.setWrapStyleWord(true);
        txtResultado.setFont(new Font("Arial", Font.PLAIN, 12));

        JScrollPane scrollPane = new JScrollPane(txtResultado);
        panel.add(scrollPane, BorderLayout.CENTER);

        return panel;
    }

    private JPanel criarPanelSul() {
        JPanel panel = new JPanel(new FlowLayout(FlowLayout.CENTER, 20, 10));

        botaoSalvar = new JButton("Salvar");
        botaoSalvar.setPreferredSize(new Dimension(100, 40));
        botaoSalvar.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                salvarTarefa();
            }
        });

        botaoExcluir = new JButton("Excluir");
        botaoExcluir.setPreferredSize(new Dimension(100, 40));
        botaoExcluir.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                excluirTarefa();
            }
        });

        panel.add(botaoSalvar);
        panel.add(botaoExcluir);

        return panel;
    }

    private void carregarProjetos() {
        abaProjeto.removeAllItems();
        try {
            Connection conn = DriverManager.getConnection("jdbc:mysql://localhost:3306/gerenciamento_software", "root", "asg2020asg");
            String sql = "SELECT id, nome FROM projeto ORDER BY nome";
            Statement stmt = conn.createStatement();
            ResultSet rs = stmt.executeQuery(sql);

            while (rs.next()) {
                int id = rs.getInt("id");
                String nome = rs.getString("nome");
                abaProjeto.addItem(id + " - " + nome);
            }

            rs.close();
            stmt.close();
            conn.close();
        } catch (SQLException e) {
            txtResultado.setText("Erro ao carregar projetos: " + e.getMessage());
        }
    }

    private void salvarTarefa() {
        String titulo = txtTitulo.getText();
        String responsavel = txtResponsavel.getText();
        String prioridade = (String) abaPrioridade.getSelectedItem();
        String projetoStr = (String) abaProjeto.getSelectedItem();

        if (projetoStr == null || projetoStr.isEmpty()) {
            txtResultado.setText("Selecione um projeto.");
            return;
        }

        try {
            int projetoId = Integer.parseInt(projetoStr.split(" - ")[0]);
            String resultado = controller.cadastrarTarefa(titulo, responsavel, prioridade, projetoId);
            txtResultado.setText(resultado);

            if (resultado.contains("sucesso")) {
                limparCampos();
            }
        } catch (Exception e) {
            txtResultado.setText("Erro: " + e.getMessage());
        }
    }

    private void excluirTarefa() {
        String idStr = txtId.getText();
        if (idStr.isEmpty()) {
            txtResultado.setText("Por favor, informe o ID da tarefa para excluir.");
            return;
        }

        try {
            int id = Integer.parseInt(idStr);
            String resultado = controller.excluirTarefa(id);
            txtResultado.setText(resultado);

            if (resultado.contains("sucesso")) {
                limparCampos();
            }
        } catch (NumberFormatException e) {
            txtResultado.setText("ID deve ser um número válido.");
        }
    }

    private void limparCampos() {
        txtId.setText("");
        txtTitulo.setText("");
        txtResponsavel.setText("");
        abaPrioridade.setSelectedIndex(0);
    }
}
