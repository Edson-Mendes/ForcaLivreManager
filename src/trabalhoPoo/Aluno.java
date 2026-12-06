package trabalhoPoo;

import trabalhoPoo.util.ValidadorUtil;

public class Aluno extends Pessoa {
	private Plano plano;
	public Aluno(int id, String nome, Plano plano) {
        super(nome, id);
		ValidadorUtil.validarNotNull(plano, "Plano");
        this.plano = plano;
    }
	public Plano getPlano() { 
		return plano; 
	}
	public void setPlano(Plano plano) {
		this.plano = plano; 
	}

    public String toCsv() {
		return "%d;%s;%d".formatted(this.getId(), this.getNome(), this.plano.getId());
    }
}
