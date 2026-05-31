package refatorado;

import java.util.LinkedList;

public class HistoricoRefatorado {
    private LinkedList<Pagina> historico;
    private int indiceAtual;

    public HistoricoRefatorado() {
        historico = new LinkedList<>();
        indiceAtual = -1;
    }

    public void acessarPagina(String titulo, String url) {
        while (historico.size() > indiceAtual + 1) {
            historico.removeLast();
        }

        historico.add(new Pagina(titulo, url));
        indiceAtual = historico.size() - 1;
        System.out.println("Página acessada com sucesso!");
    }

    public void voltarPagina() {
        if (historico.isEmpty()) {
            System.out.println("Histórico vazio.");
        } else if (indiceAtual == 0) {
            System.out.println("Não existe página anterior.");
        } else {
            indiceAtual--;
            System.out.println("Voltando para: " + historico.get(indiceAtual));
        }
    }

    public void avancarPagina() {
        if (historico.isEmpty()) {
            System.out.println("Histórico vazio.");
        } else if (indiceAtual == historico.size() - 1) {
            System.out.println("Não existe próxima página.");
        } else {
            indiceAtual++;
            System.out.println("Avançando para: " + historico.get(indiceAtual));
        }
    }

    public void mostrarPaginaAtual() {
        if (indiceAtual == -1) {
            System.out.println("Nenhuma página acessada no momento.");
        } else {
            System.out.println("Página atual: " + historico.get(indiceAtual));
        }
    }

    public void visualizarHistorico() {
        if (historico.isEmpty()) {
            System.out.println("Histórico vazio.");
            return;
        }

        System.out.println("\n========== HISTÓRICO COMPLETO ==========");
        for (int i = 0; i < historico.size(); i++) {
            String marcador = i == indiceAtual ? " <-- página atual" : "";
            System.out.println(i + " - " + historico.get(i) + marcador);
        }
        System.out.println("========================================\n");
    }

    public void removerPagina(int posicao) {
        if (historico.isEmpty()) {
            System.out.println("Histórico vazio.");
            return;
        }

        if (posicao < 0 || posicao >= historico.size()) {
            System.out.println("Posição inválida.");
            return;
        }

        Pagina removida = historico.remove(posicao);

        if (historico.isEmpty()) {
            indiceAtual = -1;
        } else if (posicao < indiceAtual) {
            indiceAtual--;
        } else if (posicao == indiceAtual) {
            if (indiceAtual >= historico.size()) {
                indiceAtual = historico.size() - 1;
            }
        }

        System.out.println("Página removida: " + removida.getTitulo());
    }

    public int getTamanho() {
        return historico.size();
    }
}
