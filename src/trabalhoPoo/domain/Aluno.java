package trabalhoPoo.domain;

import java.time.LocalDate;

public class Aluno extends Pessoa implements CSV {

    private Contrato contrato;

    public Aluno(int id, String nome, Plano plano, LocalDate inicioPlano) {
        super(nome, id);
        this.contrato = new Contrato(inicioPlano, plano);
    }

    public Contrato getContrato() {
        return contrato;
    }

    @Override
    public String toCsv() {
        return "%d;%s;%d;%s"
            .formatted(this.getId(), this.getNome(), this.getContrato().getPlano().getId(), this.getContrato().getInicio());
    }

	@Override
	public String toString() {
		return "%d - %s - Plano: %s - %s".formatted(
			this.getId(),
			this.getNome(),
			this.getContrato().getPlano().getNome(),
			this.getContrato().getStatus()
		);
	}

    public String getResumo() {
        String status = this.contrato.isAtivo() ? "ATIVO" : "VENCIDO";
        return "%d - %s - %s".formatted(this.getId(), this.getNome(), status);
    }

    public void atualizarPlano(Plano plano) {
        this.contrato.atualizarContrato(plano);
    }
}
