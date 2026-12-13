package trabalhoPoo;

import trabalhoPoo.domain.Sala;
import trabalhoPoo.util.FormatterUtil;
import trabalhoPoo.util.ValidadorUtil;
import java.time.LocalDateTime;

public class Aula {
	
    private int id;
    private Sala sala;
    private Modalidade modalidade;
    private Instrutor instrutor;
    private LocalDateTime horario;
    private int duracaoHoras;
    private int capacidade;
    
    public Aula(int id, Sala sala, Modalidade modalidade, Instrutor instrutor, LocalDateTime horario, int duracaoHoras, int capacidade) {
        ValidadorUtil.validarId(id);
        ValidadorUtil.validarCapacidade(capacidade);
        ValidadorUtil.validarHorario(horario);
        ValidadorUtil.validarDuracao(duracaoHoras);
        ValidadorUtil.validarNotNull(modalidade, "modalidade");
        ValidadorUtil.validarNotNull(instrutor, "instrutor");
        ValidadorUtil.validarNotNull(sala, "sala");
        this.id = id;
        this.sala = sala;
        this.modalidade = modalidade;
        this.instrutor = instrutor;
        this.horario = horario;
        this.duracaoHoras = duracaoHoras;
        this.capacidade = capacidade;
    }
    public int getId() { 
    	return id;
    }
    public Modalidade getModalidade() { 
    	return modalidade;
    }
    public Instrutor getInstrutor() { 
    	return instrutor;
    }
    public LocalDateTime getHorario() {
    	return horario; 
    }
    public int getCapacidade() { 
    	return capacidade;
    }

    public int getDuracaoHoras() {
        return this.duracaoHoras;
    }

    public Sala getSala() {
        return sala;
    }

    public String toCsv() {
        return "%d;%s;%d;%d;%d;%d;%d".formatted(
            this.id,
            this.horario,
            this.duracaoHoras,
            this.capacidade,
            this.modalidade.getId(),
            this.instrutor.getId(),
            this.sala.getId());
    }

    public LocalDateTime getHorarioFim() {
        return this.horario.plusHours(this.duracaoHoras);
    }

    @Override
    public String toString() {
        return "%d - %s - %s - Sala: %s - %s - Duração (horas): %d - Capacidade: %d".formatted(
            this.id,
            this.modalidade.getNome(),
            this.instrutor.getNome(),
            this.sala.getNome(),
            this.horario.format(FormatterUtil.horarioFormatter),
            this.duracaoHoras,
            this.capacidade
        );
    }
}

