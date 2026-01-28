package model;

import java.util.Objects;
import java.util.regex.Pattern;

/**
 * Classe que representa um Autor da biblioteca.
 */
public class Autor {
    private String cpf;
    private String nome;
    private String email;
    private String telefone;

    // Padrões de validação
    private static final Pattern CPF_PATTERN = Pattern.compile("\\d{11}");
    private static final Pattern TELEFONE_PATTERN = Pattern.compile("\\d{11}");
    private static final Pattern EMAIL_PATTERN = Pattern.compile("^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+$");
    private static final Pattern NOME_PATTERN = Pattern.compile("^[A-Za-zÀ-ÿ\\s]+$");

    /**
     * Construtor que recebe todos os atributos.
     */
    public Autor(String cpf, String nome, String email, String telefone) {
        this.cpf = cpf;
        this.nome = nome;
        this.email = email;
        this.telefone = telefone;
    }

    // Getters e Setters

    public String getCpf() {
        return cpf;
    }

    public void setCpf(String cpf) {
        this.cpf = cpf;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getTelefone() {
        return telefone;
    }

    public void setTelefone(String telefone) {
        this.telefone = telefone;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Autor autor = (Autor) o;
        return Objects.equals(cpf, autor.cpf);
    }

    @Override
    public int hashCode() {
        return Objects.hash(cpf);
    }

    @Override
    public String toString() {
        return nome;
    }

    /**
     * Valida os dados do autor com validações específicas.
     * @return String com mensagem de erro, ou null se válido.
     */
    public static String validar(String cpf, String nome, String email, String telefone) {
        // Validação de CPF
        if (cpf == null || cpf.trim().isEmpty()) {
            return "O campo CPF não pode estar vazio";
        }
        String cpfLimpo = cpf.replaceAll("\\D", "");
        if (cpfLimpo.length() != 11) {
            return "O CPF deve conter exatamente 11 números";
        }
        if (!CPF_PATTERN.matcher(cpfLimpo).matches()) {
            return "O CPF deve conter apenas números (11 dígitos)";
        }

        // Validação de Nome
        if (nome == null || nome.trim().isEmpty()) {
            return "O campo Nome não pode estar vazio";
        }
        if (!NOME_PATTERN.matcher(nome.trim()).matches()) {
            return "O nome deve conter apenas letras";
        }

        // Validação de E-mail
        if (email == null || email.trim().isEmpty()) {
            return "O campo E-mail não pode estar vazio";
        }
        if (!EMAIL_PATTERN.matcher(email.trim()).matches()) {
            return "O e-mail deve ter um formato válido (exemplo@dominio.com)";
        }

        // Validação de Telefone
        if (telefone == null || telefone.trim().isEmpty()) {
            return "O campo Telefone não pode estar vazio";
        }
        String telefoneLimpo = telefone.replaceAll("\\D", "");
        if (telefoneLimpo.length() != 11) {
            return "O telefone deve conter exatamente 11 números (DDD + número)";
        }
        if (!TELEFONE_PATTERN.matcher(telefoneLimpo).matches()) {
            return "O telefone deve conter apenas números";
        }

        return null;
    }
}
