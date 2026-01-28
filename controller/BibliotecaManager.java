package controller;

import java.util.ArrayList;
import model.Livro;

/**
 * Classe responsável por gerenciar os livros cadastrados.
 */
public class BibliotecaManager {
    private ArrayList<Livro> livros;

    public BibliotecaManager() {
        this.livros = new ArrayList<>();
    }

    /**
     * Adiciona um novo livro à lista, validando duplicações de ISBN.
     * @param l Livro a ser cadastrado
     * @return true se cadastrado com sucesso, false se ISBN já existe
     */
    public boolean cadastrar(Livro l) {
        if (buscarPorIsbn(l.getIsbn()) != null) {
            return false;
        }
        livros.add(l);
        return true;
    }

    /**
     * Busca um livro pelo ISBN.
     * @param isbn ISBN do livro
     * @return Livro encontrado, ou null se não existir
     */
    public Livro buscarPorIsbn(String isbn) {
        if (isbn == null) {
            return null;
        }
        return livros.stream()
                .filter(l -> l.getIsbn().equals(isbn))
                .findFirst()
                .orElse(null);
    }

    /**
     * Exclui um livro pelo ISBN.
     * @param isbn ISBN do livro a ser excluído
     * @return true se excluído com sucesso, false se não encontrado
     */
    public boolean excluirPorIsbn(String isbn) {
        Livro livro = buscarPorIsbn(isbn);
        if (livro != null) {
            livros.remove(livro);
            return true;
        }
        return false;
    }

    /**
     * Retorna uma cópia defensiva da lista de todos os livros.
     * @return Lista de livros
     */
    public ArrayList<Livro> listarTodos() {
        return new ArrayList<>(livros);
    }

    /**
     * Retorna a quantidade de livros cadastrados.
     * @return Quantidade de livros
     */
    public int getQuantidade() {
        return livros.size();
    }

    /**
     * Verifica se existe um livro com o ISBN informado.
     * @param isbn ISBN a ser verificado
     * @return true se existe, false caso contrário
     */
    public boolean existePorIsbn(String isbn) {
        return buscarPorIsbn(isbn) != null;
    }
}
