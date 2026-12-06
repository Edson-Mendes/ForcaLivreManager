package trabalhoPoo;

public class Instrutor extends Pessoa {
	
	 public Instrutor(String nome,int id) { 
		 super(nome,id); 
	 }

	public String toCsv() {
		return "%d;%s".formatted(this.getId(), this.getNome());
	}
}
