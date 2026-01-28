package view;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import controller.AutorManager;
import controller.BibliotecaManager;

/**
 * Janela principal do sistema de biblioteca.
 */
public class BibliotecaGUI extends JFrame {
    private AutorManager autorManager;
    private BibliotecaManager bibliotecaManager;

    public BibliotecaGUI(AutorManager autorManager, BibliotecaManager bibliotecaManager) {
        this.autorManager = autorManager;
        this.bibliotecaManager = bibliotecaManager;
        
        initComponents();
    }

    private void initComponents() {
        setTitle("Biblioteca");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(400, 250);
        setLocationRelativeTo(null);
        setResizable(false);

        JPanel panel = new JPanel(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(10, 10, 10, 10);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        JLabel titleLabel = new JLabel("Sistema de Biblioteca");
        titleLabel.setFont(new Font("Arial", Font.BOLD, 24));
        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.gridwidth = 2;
        gbc.anchor = GridBagConstraints.CENTER;
        panel.add(titleLabel, gbc);

        JButton btnGerenciarAutores = new JButton("Gerenciar Autores");
        btnGerenciarAutores.setFont(new Font("Arial", Font.PLAIN, 16));
        btnGerenciarAutores.setPreferredSize(new Dimension(200, 40));
        gbc.gridx = 0;
        gbc.gridy = 1;
        gbc.gridwidth = 2;
        gbc.anchor = GridBagConstraints.CENTER;
        panel.add(btnGerenciarAutores, gbc);

        btnGerenciarAutores.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                new AutoresGUI(autorManager, bibliotecaManager).setVisible(true);
            }
        });

        JButton btnGerenciarLivros = new JButton("Gerenciar Livros");
        btnGerenciarLivros.setFont(new Font("Arial", Font.PLAIN, 16));
        btnGerenciarLivros.setPreferredSize(new Dimension(200, 40));
        gbc.gridx = 0;
        gbc.gridy = 2;
        gbc.gridwidth = 2;
        gbc.anchor = GridBagConstraints.CENTER;
        panel.add(btnGerenciarLivros, gbc);

        btnGerenciarLivros.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                new LivrosGUI(autorManager, bibliotecaManager).setVisible(true);
            }
        });

        add(panel);
    }
}
