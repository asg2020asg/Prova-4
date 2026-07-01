package view;

import controller.ProjetoController;
import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class JanelaProjeto extends JFrame {
    private ProjetoController controller = new ProjetoController();
    private JTextField txtId, txtNome, txtCliente, txtPrazo;
    private JButton botaoSalvar, botaoExcluir;
    private JTextArea txtResultado;

    public JanelaProjeto() {
        setTitle("Gerenciamento de Projetos");
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setSize(600, 400);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout(10, 10));

        JPanel panelNorte = criarPanelNorte();
        JPanel panelCentro = criarPanelCentro();
        JPanel panelSul = criarPanelSul();

        add(panelNorte, BorderLayout.NORTH);
        add(panelCentro, BorderLayout.CENTER);
        add(panelSul, BorderLayout.SOUTH);

        setVisible(true);
    }

    private JPanel criarPanelNorte() {
        JPanel panel = new JPanel(new GridLayout(4, 2, 10, 10));
        panel.setBorder(BorderFactory.createTitledBorder("Cadastro de Projeto"));
        panel.setBackground(new Color(240, 240, 240));

        panel.add(new JLabel("ID (para excluir):"));
        txtId = new JTextField();
        panel.add(txtId);

        panel.add(new JLabel("Nome:"));
        txtNome = new JTextField();
        panel.add(txtNome);

        panel.add(new JLabel("Cliente:"));
        txtCliente = new JTextField();
        panel.add(txtCliente);

        panel.add(new JLabel("Prazo:"));
        txtPrazo = new JTextField();
        panel.add(txtPrazo);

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
                salvarProjeto();
            }
        });

        botaoExcluir = new JButton("Excluir");
        botaoExcluir.setPreferredSize(new Dimension(100, 40));
        botaoExcluir.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                excluirProjeto();
            }
        });

        panel.add(botaoSalvar);
        panel.add(botaoExcluir);

        return panel;
    }

    private void salvarProjeto() {
        String nome = txtNome.getText();
        String cliente = txtCliente.getText();
        String prazo = txtPrazo.getText();

        String resultado = controller.cadastrarProjeto(nome, cliente, prazo);
        txtResultado.setText(resultado);

        if (resultado.contains("sucesso")) {
            limparCampos();
        }
    }

    private void excluirProjeto() {
        String idStr = txtId.getText();
        if (idStr.isEmpty()) {
            txtResultado.setText("Por favor, informe o ID do projeto para excluir.");
            return;
        }

        try {
            int id = Integer.parseInt(idStr);
            String resultado = controller.excluirProjeto(id);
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
        txtNome.setText("");
        txtCliente.setText("");
        txtPrazo.setText("");
    }
}
