package trabalhoPoo;

/**
 * Classe que apresenta as funcionalidades do sistema para o usuário.
 */
public class Menu {

    private final Entrada entrada;
    private final Sistema sistema;

    public Menu() {
        this.entrada = Entrada.getInstance();
        this.sistema = new Sistema();
    }

    public void run() {
        int opcao;

        do {
            showMenu();
            opcao = entrada.digitarInteiro("Opcao: ");

            switch (opcao) {
                case 1:
                    sistema.cadastrarPlano();
                    break;
                case 2:
                    sistema.cadastrarAluno();
                    break;
                case 3:
                    sistema.cadastrarModalidade();
                    break;
                case 4:
                    sistema.cadastrarInstrutor();
                    break;
                case 5:
                    sistema.cadastrarSala();
                    break;
                case 6:
                    sistema.cadastrarAula();
                    break;
                case 7:
                    sistema.cadastrarReserva();
                    break;
                case 8:
                    sistema.concluirAula();
                    break;
                case 9:
                    sistema.listar();
                    break;
                case 0:
                    entrada.close();
                    System.out.println("Encerrando...");
                    break;
                default:
                    System.out.println("Opcao invalida!");
            }

        } while (opcao != 0);
    }

    private void showMenu() {
        System.out.println("\n=== FORCA LIVRE ===");
        System.out.println("1 - Cadastrar plano");
        System.out.println("2 - Cadastrar aluno");
        System.out.println("3 - Cadastrar modalidade");
        System.out.println("4 - Cadastrar instrutor");
        System.out.println("5 - Cadastrar sala");
        System.out.println("6 - Cadastrar aula");
        System.out.println("7 - Cadastrar reserva");
        System.out.println("8 - Concluir aula");
        System.out.println("9 - Listar cadastros");
        System.out.println("0 - Sair");
    }

}
