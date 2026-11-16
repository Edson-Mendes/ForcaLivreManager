package trabalhoPoo;

public abstract class Pessoa {

		private String nome;
		private int id;
		
		
		public Pessoa(String nome, int id) {
			this.id = id;
			this.nome = nome;
		}
		
		public int getID() {
			return id;
		}
		
		public String getNome() {
			return nome;
		}
				
		
		
}
