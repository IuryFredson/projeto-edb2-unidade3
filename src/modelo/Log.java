package modelo;
import java.time.LocalDateTime;

public class Log implements Comparable<Log> {
    private Integer id;
    private String acao;
    private LocalDateTime dataHora;
    private String nota;

    public Log(Integer id, String acao) {
        this.id = id;
        this.acao = acao;
        this.dataHora = LocalDateTime.now();
        this.nota = "";
    }

    public void setNota(String nota) { this.nota = nota; }

    @Override
    public int compareTo(Log o) { return this.id.compareTo(o.id); }

    @Override
    public String toString() {
        return "[Log #" + id + ": " + acao + " | Nota: " + nota + "]";
    }
}