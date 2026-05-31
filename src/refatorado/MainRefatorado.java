package refatorado;

import java.util.Scanner;

public class MainRefatorado {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        HistoricoRefatorado historico = new HistoricoRefatorado();
        int opcao;

        do {
            System.out.println("\n===== NAVEGADOR WEB - VERSÃO REFATORADA =====");
            System.out.println("1 - Acessar nova página");
            System.out.println("2 - Voltar página");
            System.out.println("3 - Avançar página");
            System.out.println("4 - Visualizar histórico completo");
            System.out.println("5 - Remover página do histórico");
            System.out.println("6 - Mostrar página atual");
            System.out.println("0 - Sair");
            System.out.print("Escolha uma opção: ");

            opcao = lerInteiro(scanner);
            scanner.nextLine();

            switch (opcao) {
                case 1:
                    System.out.print("Digite o título da página: ");
                    String titulo = scanner.nextLine();
                    System.out.print("Digite a URL da página: ");
                    String url = scanner.nextLine();
                    historico.acessarPagina(titulo, url);
                    break;
                case 2:
                    historico.voltarPagina();
                    break;
                case 3:
                    historico.avancarPagina();
                    break;
                case 4:
                    historico.visualizarHistorico();
                    break;
                case 5:
                    historico.visualizarHistorico();
                    if (historico.getTamanho() > 0) {
                        System.out.print("Digite a posição da página que deseja remover: ");
                        int posicao = lerInteiro(scanner);
                        scanner.nextLine();
                        historico.removerPagina(posicao);
                    }
                    break;
                case 6:
                    historico.mostrarPaginaAtual();
                    break;
                case 0:
                    System.out.println("Encerrando o navegador...");
                    break;
                default:
                    System.out.println("Opção inválida.");
            }
        } while (opcao != 0);

        scanner.close();
    }

    private static int lerInteiro(Scanner scanner) {
        while (!scanner.hasNextInt()) {
            System.out.print("Digite um número válido: ");
            scanner.next();
        }
        return scanner.nextInt();
    }
}
