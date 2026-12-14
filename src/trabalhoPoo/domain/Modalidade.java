package trabalhoPoo.domain;

import trabalhoPoo.util.ValidadorUtil;

public class Modalidade implements CSV {

    private int id;
    private String nome;
    private String descricao;

    public Modalidade(int id, String nome, String descricao) {
        ValidadorUtil.validarId(id);
        ValidadorUtil.validarNome(nome);
        ValidadorUtil.validarDescricao(descricao);
        this.id = id;
        this.nome = nome;
        this.descricao = descricao;
    }

    public int getId() {
        return id;
    }

    public String getNome() {
        return nome;
    }

    public String getDescricao() {
        return descricao;
    }

    @Override
    public String toCsv() {
        return "%d;%s;%s".formatted(this.id, this.nome, this.descricao);
    }
}