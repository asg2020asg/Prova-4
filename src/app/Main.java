package app;

import view.JanelaProjeto;
import view.JanelaTarefa;
import javax.swing.*;

public class Main {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(new Runnable() {
            @Override
            public void run() {
                menuPrincipal();
            }
        });
    }

    private static void menuPrincipal() {
        JFrame menu = new JFrame("Sistema de Gerenciamento de Projetos e Tarefas");
        menu.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        menu.setSize(400, 250);
        menu.setLocationRelativeTo(null);

        JPanel panel = new JPanel();
        panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));

        JLabel titulo = new JLabel("Escolha uma opção:");
        titulo.setAlignmentX(JPanel.CENTER_ALIGNMENT);
        panel.add(Box.createVerticalStrut(30));
        panel.add(titulo);
        panel.add(Box.createVerticalStrut(20));

        JButton botaoProjetos = new JButton("Gerenciar Projetos");
        botaoProjetos.setAlignmentX(JPanel.CENTER_ALIGNMENT);
        botaoProjetos.setMaximumSize(new java.awt.Dimension(200, 40));
        botaoProjetos.addActionListener(e -> new JanelaProjeto());
        panel.add(botaoProjetos);

        panel.add(Box.createVerticalStrut(10));

        JButton botaoTarefas = new JButton("Gerenciar Tarefas");
        botaoTarefas.setAlignmentX(JPanel.CENTER_ALIGNMENT);
        botaoTarefas.setMaximumSize(new java.awt.Dimension(200, 40));
        botaoTarefas.addActionListener(e -> new JanelaTarefa());
        panel.add(botaoTarefas);

        panel.add(Box.createVerticalStrut(30));

        menu.add(panel);
        menu.setVisible(true);
    }
}