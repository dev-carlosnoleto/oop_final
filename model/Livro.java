package model;

import java.time.LocalDate;
import java.util.Objects;

/**
 * Classe que representa um Livro da biblioteca.
 */
public class Livro {
    private String isbn;
    private String titulo;
    private int anoPublicacao;
    private Autor autor;

    /**
     * Construtor que recebe todos os atributos.
     */
    public Livro(String isbn, String titulo, int anoPublicacao, Autor autor) {
        this.isbn = isbn;
        this.titulo = titulo;
        this.anoPublicacao = anoPublicacao;
        this.autor = autor;
    }

    // Getters e Setters

    public String getIsbn() {
        return isbn;
    }

    public void setIsbn(String isbn) {
        this.isbn = isbn;
    }

    public String getTitulo() {
        return titulo;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public int getAnoPublicacao() {
        return anoPublicacao;
    }

    public void setAnoPublicacao(int anoPublicacao) {
        this.anoPublicacao = anoPublicacao;
    }

    public Autor getAutor() {
        return autor;
    }

    public void setAutor(Autor autor) {
        this.autor = autor;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Livro livro = (Livro) o;
        return Objects.equals(isbn, livro.isbn);
    }

    @Override
    public int hashCode() {
        return Objects.hash(isbn);
    }

    @Override
    public String toString() {
        return titulo + " - " + (autor != null ? autor.getNome() : "Sem autor");
    }

    /**
     * Valida os dados do livro.
     * @return String com mensagem de erro, ou null se válido.
     */
    public static String validar(String isbn, String titulo, int anoPublicacao, Autor autor) {
        int anoAtual = LocalDate.now().getYear();
        
        if (isbn == null || isbn.trim().isEmpty()) {
            return "O campo ISBN não pode estar vazio";
        }
        if (titulo == null || titulo.trim().isEmpty()) {
            return "O campo Título não pode estar vazio";
        }
        if (anoPublicacao < 1400 || anoPublicacao > anoAtual) {
            return "O ano de publicação deve estar entre 1400 e " + anoAtual;
        }
        if (autor == null) {
            return "Selecione um autor para o livro";
        }
        return null;
    }
}
