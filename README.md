# 📚 Sistema de Gerenciamento de Biblioteca

Sistema simples de gerenciamento de autores e livros, desenvolvido em Java com interface gráfica Swing e princípios de Programação Orientada a Objetos (POO).

---

## 📁 Estrutura do Projeto (Padrão MVC)

```
/home/cn/Músicas/poo_final/
├── model/                   # Classes de domínio
│   ├── Autor.java           # Entidade Autor com validações
│   └── Livro.java           # Entidade Livro
├── controller/              # Classes de controle
│   ├── AutorManager.java    # Gerenciamento de autores
│   └── BibliotecaManager.java # Gerenciamento de livros
├── view/                    # Interfaces gráficas
│   ├── BibliotecaGUI.java   # Janela principal
│   ├── AutoresGUI.java      # CRUD de autores
│   └── LivrosGUI.java       # CRUD de livros
├── main/                    # Ponto de entrada
│   └── Main.java            # Classe main
└── run.sh                   # Script de execução automática
```

---

## ✅ Pré-requisitos

- **Java JDK 17** ou superior
- **Sistema operacional** com terminal (Linux, macOS ou Windows)

---

## ☕ Instalação do Java (se necessário)

### Linux (Ubuntu/Debian):
```bash
sudo apt update
sudo apt install openjdk-17-jdk
```

---

## 🚀 Como Executar

### Script Automático

```bash
cd /home/cn/Músicas/poo_final
./run.sh
```

O script `run.sh` irá:
1. Compilar todos os arquivos Java automaticamente
2. Verificar se houve erro na compilação
3. Executar o programa se a compilação for bem-sucedida

---


## ✨ Funcionalidades

### 👤 Gerenciamento de Autores
- ✅ Cadastrar autor (CPF, Nome, E-mail, Telefone)
- ✅ Buscar autor por CPF
- ✅ Excluir autor por CPF
- ✅ Listar todos os autores

### 📖 Gerenciamento de Livros
- ✅ Cadastrar livro (ISBN, Título, Ano, Autor)
- ✅ Buscar livro por ISBN
- ✅ Excluir livro
- ✅ Listar todos os livros
- ✅ Atualizar lista de autores no combobox


