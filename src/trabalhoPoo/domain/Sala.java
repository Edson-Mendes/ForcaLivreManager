package trabalhoPoo.domain;

/**
 * Representa uma sala do Box Força Livre, as salas são o lugares em que as aulas são realizadas.
 */
public class Sala {

    private final int id;
    private final String nome;

    public Sala(int id, String nome) {
        this.id = id;
        this.nome = nome;
    }

    public int getId() {
        return id;
    }

    public String getNome() {
        return nome;
    }

    @Override
    public String toString() {
        return "%d - %s".formatted(this.id, this.nome);
    }

    public String toCsv() {
        return "%d;%s".formatted(this.id, this.nome);
    }
}
