package trabalhoPoo.domain;

import trabalhoPoo.util.ValidadorUtil;

public abstract class Pessoa {

    private String nome;
    private int id;

    public Pessoa(String nome, int id) {
        ValidadorUtil.validarId(id);
        ValidadorUtil.validarNome(nome);
        this.id = id;
        this.nome = nome;
    }

    public int getId() {
        return id;
    }

    public String getNome() {
        return nome;
    }

}
