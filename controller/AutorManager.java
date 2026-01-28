package controller;

import java.util.ArrayList;
import model.Autor;

/**
 * Classe responsável por gerenciar os autores cadastrados.
 */
public class AutorManager {
    private ArrayList<Autor> autores;

    public AutorManager() {
        this.autores = new ArrayList<>();
    }

    /**
     * Adiciona um novo autor à lista, validando duplicações de CPF.
     * @param a Autor a ser cadastrado
     * @return true se cadastrado com sucesso, false se CPF já existe
     */
    public boolean cadastrar(Autor a) {
        if (buscarPorCpf(a.getCpf()) != null) {
            return false;
        }
        autores.add(a);
        return true;
    }

    /**
     * Busca um autor pelo CPF.
     * @param cpf CPF do autor
     * @return Autor encontrado, ou null se não existir
     */
    public Autor buscarPorCpf(String cpf) {
        if (cpf == null) {
            return null;
        }
        return autores.stream()
                .filter(a -> a.getCpf().equals(cpf))
                .findFirst()
                .orElse(null);
    }

    /**
     * Exclui um autor pelo CPF.
     * @param cpf CPF do autor a ser excluído
     * @return true se excluído com sucesso, false se não encontrado
     */
    public boolean excluirPorCpf(String cpf) {
        Autor autor = buscarPorCpf(cpf);
        if (autor != null) {
            autores.remove(autor);
            return true;
        }
        return false;
    }

    /**
     * Retorna uma cópia defensiva da lista de todos os autores.
     * @return Lista de autores
     */
    public ArrayList<Autor> listarTodos() {
        return new ArrayList<>(autores);
    }

    /**
     * Retorna a quantidade de autores cadastrados.
     * @return Quantidade de autores
     */
    public int getQuantidade() {
        return autores.size();
    }

    /**
     * Verifica se existe um autor com o CPF informado.
     * @param cpf CPF a ser verificado
     * @return true se existe, false caso contrário
     */
    public boolean existePorCpf(String cpf) {
        return buscarPorCpf(cpf) != null;
    }
}
