package trabalhoPoo;

public class Reserva {
    private int id;
    private Aluno aluno;
    private Aula aula;
    private boolean presente;
    public Reserva(int id, Aluno aluno, Aula aula) {
        this.id = id;
        this.aluno = aluno;
        this.aula = aula;
        this.presente = false;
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
    public boolean GetPresente() { 
    	return presente;
    }
    public void registrarPresenca() {
    	presente = true; }
}