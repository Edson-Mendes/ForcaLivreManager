package trabalhoPoo;

import trabalhoPoo.util.ValidadorUtil;

public class Plano {

    private int id;
    private String nome;
    private int duracao;

    public Plano(int id, String nome, int duracao) {
        ValidadorUtil.validarId(id);
        ValidadorUtil.validarNome(nome);
        ValidadorUtil.validarDuracao(duracao);
        this.id = id;
        this.nome = nome.trim();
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
