package trabalhoPoo.domain;

import trabalhoPoo.util.FormatterUtil;
import trabalhoPoo.util.ValidadorUtil;

public class Reserva implements CSV {
    private int id;
    private Aluno aluno;
    private Aula aula;
    private boolean presente;

    public Reserva(int id, Aluno aluno, Aula aula) {
        this(id, aluno, aula, false);
    }

    public Reserva(int id, Aluno aluno, Aula aula, boolean presente) {
        ValidadorUtil.validarId(id);
        ValidadorUtil.validarNotNull(aluno, "Aluno");
        ValidadorUtil.validarNotNull(aula, "Aula");
        this.id = id;
        this.aluno = aluno;
        this.aula = aula;
        this.presente = presente;
    }

    public int getId() {
        return id;
    }

    public Aluno getAluno() {
        return aluno;
    }

    public Aula getAula() {
        return aula;
    }

    public boolean isPresente() {
        return presente;
    }

    public void registrarPresenca() {
        presente = true;
    }

    @Override
    public String toCsv() {
        return "%d;%d;%d;%b".formatted(this.id, this.getAluno().getId(), this.getAula().getId(), this.presente);
    }

    @Override
    public String toString() {
        return this.aula.isConcluido()
            ? "%d - %s - %s - %s - Presente: %b".formatted(this.id,
            this.aluno.getNome(),
            this.getAula().getModalidade().getNome(),
            this.getAula().getHorario().format(FormatterUtil.horarioFormatter),
            this.presente)
            : "%d - %s - %s - %s".formatted(this.id,
            this.aluno.getNome(),
            this.getAula().getModalidade().getNome(),
            this.getAula().getHorario().format(FormatterUtil.horarioFormatter));
    }

}