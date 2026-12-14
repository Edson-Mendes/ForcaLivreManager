package trabalhoPoo.domain;

import trabalhoPoo.util.ValidadorUtil;

import java.time.LocalDate;

public class Contrato {

    private final LocalDate inicio;
    private final Plano plano;

    public Contrato(LocalDate inicio, Plano plano) {
        ValidadorUtil.validarNotNull(inicio, "Início plano");
        ValidadorUtil.validarNotNull(plano, "Plano");
        this.inicio = inicio;
        this.plano = plano;
    }

    public boolean isAtivo() {
        LocalDate now = LocalDate.now();
        return !now.isAfter(inicio.plusDays(plano.getDuracao()));
    }

    public String getStatus() {
        return this.isAtivo() ? "ATIVO" : "VENCIDO";
    }

    public LocalDate getInicio() {
        return inicio;
    }

    public Plano getPlano() {
        return plano;
    }
}
