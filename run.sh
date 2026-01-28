#!/bin/bash

# Script para compilar e executar o Sistema de Biblioteca

echo "=== Sistema de Biblioteca ==="
echo ""

# Limpa arquivos de compilacao anteriores
echo "Limpando arquivos anteriores..."
rm -f *.class model/*.class controller/*.class view/*.class main/*.class 2>/dev/null

echo "Compilando arquivos Java..."
javac -encoding UTF-8 model/Autor.java model/Livro.java \
    controller/AutorManager.java controller/BibliotecaManager.java \
    view/BibliotecaGUI.java view/AutoresGUI.java view/LivrosGUI.java \
    main/Main.java

# Verifica se a compilacao foi bem-sucedida
if [ $? -eq 0 ]; then
    echo "✓ Compilacao concluida com sucesso!"
    echo ""
    echo "Executando o sistema..."
    java -cp .:main Main
else
    echo "✗ Erro na compilacao!"
    echo "Verifique se o Java JDK esta instalado"
    exit 1
fi
