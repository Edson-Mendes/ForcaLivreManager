package trabalhoPoo.domain;

public class Instrutor extends Pessoa implements CSV {

    public Instrutor(String nome, int id) {
        super(nome, id);
    }

    @Override
    public String toCsv() {
        return "%d;%s".formatted(this.getId(), this.getNome());
    }
}
