package manual;

public class NoPagina {
    Pagina pagina;
    NoPagina anterior;
    NoPagina proximo;

    public NoPagina(Pagina pagina) {
        this.pagina = pagina;
        this.anterior = null;
        this.proximo = null;
    }
}
