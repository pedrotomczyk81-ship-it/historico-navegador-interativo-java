package manual;

public class HistoricoManual {
    private NoPagina inicio;
    private NoPagina fim;
    private NoPagina atual;
    private int tamanho;

    public HistoricoManual() {
        this.inicio = null;
        this.fim = null;
        this.atual = null;
        this.tamanho = 0;
    }

    public void acessarPagina(String titulo, String url) {
        Pagina pagina = new Pagina(titulo, url);
        NoPagina novo = new NoPagina(pagina);

        if (inicio == null) {
            inicio = novo;
            fim = novo;
            atual = novo;
        } else {
            if (atual != fim) {
                NoPagina remover = atual.proximo;
                while (remover != null) {
                    tamanho--;
                    remover = remover.proximo;
                }
                atual.proximo = null;
                fim = atual;
            }

            fim.proximo = novo;
            novo.anterior = fim;
            fim = novo;
            atual = novo;
        }

        tamanho++;
        System.out.println("Página acessada com sucesso!");
    }

    public void voltarPagina() {
        if (atual == null) {
            System.out.println("Histórico vazio.");
        } else if (atual.anterior == null) {
            System.out.println("Não existe página anterior.");
        } else {
            atual = atual.anterior;
            System.out.println("Voltando para: " + atual.pagina);
        }
    }

    public void avancarPagina() {
        if (atual == null) {
            System.out.println("Histórico vazio.");
        } else if (atual.proximo == null) {
            System.out.println("Não existe próxima página.");
        } else {
            atual = atual.proximo;
            System.out.println("Avançando para: " + atual.pagina);
        }
    }

    public void mostrarPaginaAtual() {
        if (atual == null) {
            System.out.println("Nenhuma página acessada no momento.");
        } else {
            System.out.println("Página atual: " + atual.pagina);
        }
    }

    public void visualizarHistorico() {
        if (inicio == null) {
            System.out.println("Histórico vazio.");
            return;
        }

        System.out.println("\n========== HISTÓRICO COMPLETO ==========");
        NoPagina aux = inicio;
        int posicao = 0;

        while (aux != null) {
            String marcador = aux == atual ? " <-- página atual" : "";
            System.out.println(posicao + " - " + aux.pagina + marcador);
            aux = aux.proximo;
            posicao++;
        }
        System.out.println("========================================\n");
    }

    public void removerPagina(int posicao) {
        if (inicio == null) {
            System.out.println("Histórico vazio.");
            return;
        }

        if (posicao < 0 || posicao >= tamanho) {
            System.out.println("Posição inválida.");
            return;
        }

        NoPagina removido;

        if (posicao == 0) {
            removido = inicio;
            inicio = inicio.proximo;

            if (inicio != null) {
                inicio.anterior = null;
            } else {
                fim = null;
            }
        } else if (posicao == tamanho - 1) {
            removido = fim;
            fim = fim.anterior;
            fim.proximo = null;
        } else {
            removido = inicio;
            int contador = 0;

            while (contador < posicao) {
                removido = removido.proximo;
                contador++;
            }

            removido.anterior.proximo = removido.proximo;
            removido.proximo.anterior = removido.anterior;
        }

        if (removido == atual) {
            if (removido.anterior != null) {
                atual = removido.anterior;
            } else {
                atual = inicio;
            }
        }

        tamanho--;
        System.out.println("Página removida: " + removido.pagina.getTitulo());
    }

    public int getTamanho() {
        return tamanho;
    }
}
