PROJETO: Histórico de Navegação de um Navegador Web

Este projeto implementa um histórico de navegação em Java com menu interativo no console.
O usuário escolhe o que deseja fazer durante a execução do programa.

Funcionalidades:
1 - Acessar nova página
2 - Voltar página
3 - Avançar página
4 - Visualizar histórico completo
5 - Remover página do histórico
6 - Mostrar página atual
0 - Sair

A classe Pagina possui:
- título da página
- URL
- horário de acesso

VERSÃO MANUAL:
Pasta: src/manual
Implementada sem estruturas prontas, usando lista duplamente encadeada manual.
Classes:
- Pagina.java
- NoPagina.java
- HistoricoManual.java
- MainManual.java

VERSÃO REFATORADA:
Pasta: src/refatorado
Implementada com estrutura pronta LinkedList.
Classes:
- Pagina.java
- HistoricoRefatorado.java
- MainRefatorado.java

COMO COMPILAR PELO TERMINAL:
Entre na pasta do projeto e execute:

javac -d bin src/manual/*.java src/refatorado/*.java

COMO EXECUTAR A VERSÃO MANUAL:
java -cp bin manual.MainManual

COMO EXECUTAR A VERSÃO REFATORADA:
java -cp bin refatorado.MainRefatorado
