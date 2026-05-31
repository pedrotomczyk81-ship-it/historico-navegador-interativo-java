package manual;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class Pagina {
    private String titulo;
    private String url;
    private LocalDateTime horarioAcesso;

    public Pagina(String titulo, String url) {
        this.titulo = titulo;
        this.url = url;
        this.horarioAcesso = LocalDateTime.now();
    }

    public String getTitulo() {
        return titulo;
    }

    public String getUrl() {
        return url;
    }

    public LocalDateTime getHorarioAcesso() {
        return horarioAcesso;
    }

    @Override
    public String toString() {
        DateTimeFormatter formato = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm:ss");
        return "Título: " + titulo + " | URL: " + url + " | Acesso: " + horarioAcesso.format(formato);
    }
}
