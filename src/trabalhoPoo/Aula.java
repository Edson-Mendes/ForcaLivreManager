package trabalhoPoo;

import java.time.LocalDateTime;

public class Aula {
	
    private int id;
    private Modalidade modalidade;
    private Instrutor instrutor;
    private LocalDateTime horario;
    private int capacidade;
    
    public Aula(int id, Modalidade modalidade, Instrutor instrutor, LocalDateTime horario, int capacidade) {
        if (capacidade <= 0) {
        	System.out.println("Capacidade deve ser positiva");
        	return;
        }
        this.id = id;
        this.modalidade = modalidade;
        this.instrutor = instrutor;
        this.horario = horario;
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

    public String toCsv() {
        return "%d;%s;%d;%d;%d".formatted(
            this.id, this.horario, this.capacidade, this.modalidade.getId(), this.instrutor.getID());
    }
}

