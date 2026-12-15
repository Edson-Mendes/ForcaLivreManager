package trabalhoPoo;

import trabalhoPoo.exception.ArquivoException;

public class Main {

    public static void main(String[] args) {
        try {
            Menu menu = new Menu();
            menu.run();
        } catch (ArquivoException exception) {
            System.out.printf("Falha no sistema, mensagem: %s%n", exception.getMessage());
            System.out.println("Encerrando programa...");
        }
    }

}
