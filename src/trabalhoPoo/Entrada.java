package trabalhoPoo;

import java.util.Scanner;

public class Entrada {

    private static Entrada entrada;

    private final Scanner scanner;

    private Entrada() {
        this.scanner = new Scanner(System.in);
    }

    public static Entrada getInstance() {
        if (entrada == null) {
            entrada = new Entrada();
        }
        return entrada;
    }

    /**
     * Solicita entrada de inteiro do usuário.
     * Se entrada não puder ser parseada para int é solicitado a entrada novamente.
     */
    public int digitarInteiro(String rotulo) {
        do {
            System.out.print(rotulo);
            String texto = scanner.nextLine();
            try {
                int valor = Integer.parseInt(texto);
                return valor;
            } catch (NumberFormatException exception) {
                System.out.println("   Entrada inválida, digite novamente");
            }
        } while (true);
    }

    /**
     * Solicita entrada de texto do usuário.
     * Se entrada do usuário vazio ou em branco é solicitado a entrada novamente.
     */
    public String digitarTexto(String rotulo) {
        String texto = null;
        do {
            System.out.print(rotulo);
            texto = scanner.nextLine();
        } while (isTextoInvalido(texto));
        return texto;
    }

    public String digitarSimNao(String rotulo) {
        String texto = null;
        do {
            System.out.print(rotulo);
            texto = scanner.nextLine();
        } while (isTextoInvalido(texto) || isSimNaoInvalido(texto));
        return texto;
    }

    public void close() {
        scanner.close();
    }

    /**
     * Valida se o texto é null ou está em branco.
     */
    private boolean isTextoInvalido(String texto) {
        boolean isInvalido = texto == null || texto.isBlank();
        if (isInvalido)
            System.out.println("   Entrada inválida, digite novamente");
        return isInvalido;
    }

    private static boolean isSimNaoInvalido(String texto) {
        boolean isInvalido = texto != null && (texto.equalsIgnoreCase("s") || texto.equalsIgnoreCase("n"));
        isInvalido = !isInvalido;
        if (isInvalido)
            System.out.println("   Entrada inválida, digite 's' ou 'n'");
        return isInvalido;
    }

}
