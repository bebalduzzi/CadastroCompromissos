import java.time.LocalDate;
import java.time.LocalTime;

public class Compromisso {
    private Contato contato;
    private Local local;
    private LocalDate data;
    private LocalTime hora;
    private String observacao;

    public Compromisso(Contato contato, Local local, LocalDate data,
                       LocalTime hora, String observacao) {
        this.contato = contato;
        this.local = local;
        this.data = data;
        this.hora = hora;
        this.observacao = observacao;
    }

    public Contato getContato() { return contato; }
    public Local getLocal() { return local; }
    public LocalDate getData() { return data; }
    public LocalTime getHora() { return hora; }
    public String getObservacao() { return observacao; }
}
