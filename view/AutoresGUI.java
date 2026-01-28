package view;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.ArrayList;
import model.Autor;
import controller.AutorManager;
import controller.BibliotecaManager;

/**
 * Janela de gerenciamento de autores.
 */
public class AutoresGUI extends JFrame {
    private AutorManager autorManager;
    private BibliotecaManager bibliotecaManager;
    
    private JTextField txtCpf;
    private JTextField txtNome;
    private JTextField txtEmail;
    private JTextField txtTelefone;
    private JTable tabela;
    private DefaultTableModel tableModel;

    public AutoresGUI(AutorManager autorManager, BibliotecaManager bibliotecaManager) {
        this.autorManager = autorManager;
        this.bibliotecaManager = bibliotecaManager;
        
        initComponents();
        atualizarTabela();
    }

    private void initComponents() {
        setTitle("Autores");
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setSize(900, 600);
        setLocationRelativeTo(null);
        setResizable(true);

        JPanel panel = new JPanel(new BorderLayout(10, 10));
        panel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        // Painel de formulário
        JPanel formPanel = new JPanel(new GridLayout(2, 4, 10, 10));
        formPanel.setBorder(BorderFactory.createTitledBorder("Dados do Autor"));

        txtCpf = new JTextField();
        txtNome = new JTextField();
        txtEmail = new JTextField();
        txtTelefone = new JTextField();

        formPanel.add(criarLabeledField("CPF:", txtCpf));
        formPanel.add(criarLabeledField("Nome:", txtNome));
        formPanel.add(criarLabeledField("E-mail:", txtEmail));
        formPanel.add(criarLabeledField("Telefone:", txtTelefone));

        panel.add(formPanel, BorderLayout.NORTH);

        // Tabela
        String[] colunas = {"CPF", "Nome", "E-mail", "Telefone"};
        tableModel = new DefaultTableModel(colunas, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        tabela = new JTable(tableModel);
        JScrollPane scrollPane = new JScrollPane(tabela);
        scrollPane.setBorder(BorderFactory.createTitledBorder("Autores Cadastrados"));
        panel.add(scrollPane, BorderLayout.CENTER);

        // Painel de botões
        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 10));

        JButton btnCadastrar = new JButton("Cadastrar");
        btnCadastrar.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                cadastrar();
            }
        });
        buttonPanel.add(btnCadastrar);

        JButton btnBuscar = new JButton("Buscar por CPF");
        btnBuscar.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                buscar();
            }
        });
        buttonPanel.add(btnBuscar);

        JButton btnExcluir = new JButton("Excluir por CPF");
        btnExcluir.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                excluir();
            }
        });
        buttonPanel.add(btnExcluir);

        JButton btnListar = new JButton("Listar Todos");
        btnListar.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                atualizarTabela();
            }
        });
        buttonPanel.add(btnListar);

        JButton btnFechar = new JButton("Fechar");
        btnFechar.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                dispose();
            }
        });
        buttonPanel.add(btnFechar);

        panel.add(buttonPanel, BorderLayout.SOUTH);

        add(panel);
    }

    private JPanel criarLabeledField(String label, JTextField field) {
        JPanel panel = new JPanel(new BorderLayout(5, 5));
        JLabel lbl = new JLabel(label);
        lbl.setPreferredSize(new Dimension(60, 20));
        panel.add(lbl, BorderLayout.NORTH);
        panel.add(field, BorderLayout.CENTER);
        return panel;
    }

    private void cadastrar() {
        String cpf = txtCpf.getText().trim();
        String nome = txtNome.getText().trim();
        String email = txtEmail.getText().trim();
        String telefone = txtTelefone.getText().trim();

        String erro = Autor.validar(cpf, nome, email, telefone);
        if (erro != null) {
            JOptionPane.showMessageDialog(this, erro, "Erro de Validação", JOptionPane.ERROR_MESSAGE);
            return;
        }

        Autor autor = new Autor(cpf, nome, email, telefone);
        if (autorManager.cadastrar(autor)) {
            JOptionPane.showMessageDialog(this, "Autor cadastrado com sucesso!", "Sucesso", JOptionPane.INFORMATION_MESSAGE);
            limparCampos();
            atualizarTabela();
        } else {
            JOptionPane.showMessageDialog(this, "Já existe um autor com este CPF!", "Erro", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void buscar() {
        String cpf = txtCpf.getText().trim();
        if (cpf.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Digite o CPF para buscar", "Erro", JOptionPane.ERROR_MESSAGE);
            return;
        }

        Autor autor = autorManager.buscarPorCpf(cpf);
        if (autor != null) {
            txtNome.setText(autor.getNome());
            txtEmail.setText(autor.getEmail());
            txtTelefone.setText(autor.getTelefone());
            JOptionPane.showMessageDialog(this, "Autor encontrado!", "Sucesso", JOptionPane.INFORMATION_MESSAGE);
        } else {
            JOptionPane.showMessageDialog(this, "Autor não encontrado!", "Aviso", JOptionPane.WARNING_MESSAGE);
        }
    }

    private void excluir() {
        String cpf = txtCpf.getText().trim();
        if (cpf.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Digite o CPF para excluir", "Erro", JOptionPane.ERROR_MESSAGE);
            return;
        }

        int confirmacao = JOptionPane.showConfirmDialog(this, 
            "Tem certeza que deseja excluir este autor?", 
            "Confirmação", 
            JOptionPane.YES_NO_OPTION);
        
        if (confirmacao == JOptionPane.YES_OPTION) {
            if (autorManager.excluirPorCpf(cpf)) {
                JOptionPane.showMessageDialog(this, "Autor excluído com sucesso!", "Sucesso", JOptionPane.INFORMATION_MESSAGE);
                limparCampos();
                atualizarTabela();
            } else {
                JOptionPane.showMessageDialog(this, "Autor não encontrado!", "Erro", JOptionPane.ERROR_MESSAGE);
            }
        }
    }

    private void limparCampos() {
        txtCpf.setText("");
        txtNome.setText("");
        txtEmail.setText("");
        txtTelefone.setText("");
    }

    private void atualizarTabela() {
        tableModel.setRowCount(0);
        ArrayList<Autor> autores = autorManager.listarTodos();
        
        for (Autor autor : autores) {
            Object[] linha = {
                autor.getCpf(),
                autor.getNome(),
                autor.getEmail(),
                autor.getTelefone()
            };
            tableModel.addRow(linha);
        }
    }
}
