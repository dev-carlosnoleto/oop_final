package view;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.ArrayList;
import model.Autor;
import model.Livro;
import controller.AutorManager;
import controller.BibliotecaManager;

/**
 * Janela de gerenciamento de livros.
 */
public class LivrosGUI extends JFrame {
    private AutorManager autorManager;
    private BibliotecaManager bibliotecaManager;
    
    private JTextField txtIsbn;
    private JTextField txtTitulo;
    private JTextField txtAno;
    private JComboBox<Autor> comboAutores;
    private JTable tabela;
    private DefaultTableModel tableModel;

    public LivrosGUI(AutorManager autorManager, BibliotecaManager bibliotecaManager) {
        this.autorManager = autorManager;
        this.bibliotecaManager = bibliotecaManager;
        
        initComponents();
        atualizarComboAutores();
        atualizarTabela();
    }

    private void initComponents() {
        setTitle("Livros");
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setSize(900, 600);
        setLocationRelativeTo(null);
        setResizable(true);

        JPanel panel = new JPanel(new BorderLayout(10, 10));
        panel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        // Painel de formulário
        JPanel formPanel = new JPanel(new GridLayout(2, 4, 10, 10));
        formPanel.setBorder(BorderFactory.createTitledBorder("Dados do Livro"));

        txtIsbn = new JTextField();
        txtTitulo = new JTextField();
        txtAno = new JTextField();
        comboAutores = new JComboBox<>();

        formPanel.add(criarLabeledField("ISBN:", txtIsbn));
        formPanel.add(criarLabeledField("Título:", txtTitulo));
        formPanel.add(criarLabeledField("Ano:", txtAno));
        formPanel.add(criarLabeledField("Autor:", comboAutores));

        panel.add(formPanel, BorderLayout.NORTH);

        // Tabela
        String[] colunas = {"ISBN", "Título", "Ano", "Autor"};
        tableModel = new DefaultTableModel(colunas, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        tabela = new JTable(tableModel);
        JScrollPane scrollPane = new JScrollPane(tabela);
        scrollPane.setBorder(BorderFactory.createTitledBorder("Livros Cadastrados"));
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

        JButton btnBuscar = new JButton("Buscar por ISBN");
        btnBuscar.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                buscar();
            }
        });
        buttonPanel.add(btnBuscar);

        JButton btnExcluir = new JButton("Excluir");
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

        JButton btnAtualizarAutores = new JButton("Atualizar Autores");
        btnAtualizarAutores.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                atualizarComboAutores();
            }
        });
        buttonPanel.add(btnAtualizarAutores);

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

    private JPanel criarLabeledField(String label, JComponent field) {
        JPanel panel = new JPanel(new BorderLayout(5, 5));
        JLabel lbl = new JLabel(label);
        lbl.setPreferredSize(new Dimension(60, 20));
        panel.add(lbl, BorderLayout.NORTH);
        panel.add(field, BorderLayout.CENTER);
        return panel;
    }

    private void atualizarComboAutores() {
        comboAutores.removeAllItems();
        ArrayList<Autor> autores = autorManager.listarTodos();
        
        for (Autor autor : autores) {
            comboAutores.addItem(autor);
        }
    }

    private void cadastrar() {
        String isbn = txtIsbn.getText().trim();
        String titulo = txtTitulo.getText().trim();
        String anoStr = txtAno.getText().trim();
        Autor autor = (Autor) comboAutores.getSelectedItem();

        if (isbn.isEmpty()) {
            JOptionPane.showMessageDialog(this, "O campo ISBN não pode estar vazio", "Erro de Validação", JOptionPane.ERROR_MESSAGE);
            return;
        }
        if (titulo.isEmpty()) {
            JOptionPane.showMessageDialog(this, "O campo Título não pode estar vazio", "Erro de Validação", JOptionPane.ERROR_MESSAGE);
            return;
        }
        if (anoStr.isEmpty()) {
            JOptionPane.showMessageDialog(this, "O campo Ano não pode estar vazio", "Erro de Validação", JOptionPane.ERROR_MESSAGE);
            return;
        }
        if (autor == null) {
            JOptionPane.showMessageDialog(this, "Selecione um autor para o livro", "Erro de Validação", JOptionPane.ERROR_MESSAGE);
            return;
        }

        int anoPublicacao;
        try {
            anoPublicacao = Integer.parseInt(anoStr);
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(this, "O ano deve ser um número válido", "Erro de Validação", JOptionPane.ERROR_MESSAGE);
            return;
        }

        String erro = Livro.validar(isbn, titulo, anoPublicacao, autor);
        if (erro != null) {
            JOptionPane.showMessageDialog(this, erro, "Erro de Validação", JOptionPane.ERROR_MESSAGE);
            return;
        }

        Livro livro = new Livro(isbn, titulo, anoPublicacao, autor);
        if (bibliotecaManager.cadastrar(livro)) {
            JOptionPane.showMessageDialog(this, "Livro cadastrado com sucesso!", "Sucesso", JOptionPane.INFORMATION_MESSAGE);
            limparCampos();
            atualizarTabela();
        } else {
            JOptionPane.showMessageDialog(this, "Já existe um livro com este ISBN!", "Erro", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void buscar() {
        String isbn = txtIsbn.getText().trim();
        if (isbn.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Digite o ISBN para buscar", "Erro", JOptionPane.ERROR_MESSAGE);
            return;
        }

        Livro livro = bibliotecaManager.buscarPorIsbn(isbn);
        if (livro != null) {
            txtTitulo.setText(livro.getTitulo());
            txtAno.setText(String.valueOf(livro.getAnoPublicacao()));
            comboAutores.setSelectedItem(livro.getAutor());
            JOptionPane.showMessageDialog(this, "Livro encontrado!", "Sucesso", JOptionPane.INFORMATION_MESSAGE);
        } else {
            JOptionPane.showMessageDialog(this, "Livro não encontrado!", "Aviso", JOptionPane.WARNING_MESSAGE);
        }
    }

    private void excluir() {
        String isbn = txtIsbn.getText().trim();
        if (isbn.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Digite o ISBN para excluir", "Erro", JOptionPane.ERROR_MESSAGE);
            return;
        }

        int confirmacao = JOptionPane.showConfirmDialog(this, 
            "Tem certeza que deseja excluir este livro?", 
            "Confirmação", 
            JOptionPane.YES_NO_OPTION);
        
        if (confirmacao == JOptionPane.YES_OPTION) {
            if (bibliotecaManager.excluirPorIsbn(isbn)) {
                JOptionPane.showMessageDialog(this, "Livro excluído com sucesso!", "Sucesso", JOptionPane.INFORMATION_MESSAGE);
                limparCampos();
                atualizarTabela();
            } else {
                JOptionPane.showMessageDialog(this, "Livro não encontrado!", "Erro", JOptionPane.ERROR_MESSAGE);
            }
        }
    }

    private void limparCampos() {
        txtIsbn.setText("");
        txtTitulo.setText("");
        txtAno.setText("");
        comboAutores.setSelectedIndex(-1);
    }

    private void atualizarTabela() {
        tableModel.setRowCount(0);
        ArrayList<Livro> livros = bibliotecaManager.listarTodos();
        
        for (Livro livro : livros) {
            Object[] linha = {
                livro.getIsbn(),
                livro.getTitulo(),
                livro.getAnoPublicacao(),
                livro.getAutor() != null ? livro.getAutor().getNome() : "Sem autor"
            };
            tableModel.addRow(linha);
        }
    }
}
