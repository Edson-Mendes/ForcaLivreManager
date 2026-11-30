package trabalhoPoo;

public class Plano {

    private int id;
    private String nome;
    private int duracao;

    public Plano(int id, String nome, int duracao) {
        this.id = id;
        this.nome = nome;
        this.duracao = duracao;
    }

    public int getId() {
        return id;
    }

    public String getNome() {
        return nome;
    }

    public int getDuracao() {
        return duracao;
    }


    public String toCsv() {
        return "%d;%s;%d".formatted(this.id, this.nome, this.duracao);
    }
}
