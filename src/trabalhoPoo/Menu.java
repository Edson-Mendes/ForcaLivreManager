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
                    runPlano();
                    break;
                case 2:
                    runAluno();
                    break;
                case 3:
                    runModalidade();
                    break;
                case 4:
                    runInstrutores();
                    break;
                case 5:
                    runSalas();
                    break;
                case 6:
                    runAulas();
                    break;
                case 7:
                    runReservas();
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

    private void runPlano() {
        int opcao;

        do {
            showPlanoMenu();
            opcao = entrada.digitarInteiro("Opcao: ");

            switch (opcao) {
                case 1:
                    sistema.cadastrarPlano();
                    break;
                case 2:
                    sistema.listarPlanos();
                    break;
                case 0:
                    break;
                default:
                    System.out.println("Opcao invalida!");
            }

        } while (opcao != 0);
    }

    private void runAluno() {
        int opcao;

        do {
            showAlunoMenu();
            opcao = entrada.digitarInteiro("Opcao: ");

            switch (opcao) {
                case 1:
                    sistema.cadastrarAluno();
                    break;
                case 2:
                    sistema.listarAlunos();
                    break;
                case 3:
                    sistema.listarAlunosAtivos();
                    break;
                case 4:
                    sistema.listarAlunosVencido();
                    break;
                case 5:
                    sistema.renovarPlano();
                    break;
                case 6:
                    sistema.relatorioAluno();
                    break;
                case 0:
                    break;
                default:
                    System.out.println("Opcao invalida!");
            }

        } while (opcao != 0);
    }

    private void runModalidade() {
        int opcao;

        do {
            showModalidadeMenu();
            opcao = entrada.digitarInteiro("Opcao: ");

            switch (opcao) {
                case 1:
                    sistema.cadastrarModalidade();
                    break;
                case 2:
                    sistema.listarModalidades();
                    break;
                case 3:
                    sistema.relatorioModalidade();
                    break;
                case 0:
                    break;
                default:
                    System.out.println("Opcao invalida!");
            }

        } while (opcao != 0);
    }

    private void runInstrutores() {
        int opcao;

        do {
            showInstrutorMenu();
            opcao = entrada.digitarInteiro("Opcao: ");

            switch (opcao) {
                case 1:
                    sistema.cadastrarInstrutor();
                    break;
                case 2:
                    sistema.listarInstrutores();
                    break;
                case 0:
                    break;
                default:
                    System.out.println("Opcao invalida!");
            }

        } while (opcao != 0);
    }

    private void runSalas() {
        int opcao;

        do {
            showSalaMenu();
            opcao = entrada.digitarInteiro("Opcao: ");

            switch (opcao) {
                case 1:
                    sistema.cadastrarSala();
                    break;
                case 2:
                    sistema.listarSalas();
                    break;
                case 0:
                    break;
                default:
                    System.out.println("Opcao invalida!");
            }

        } while (opcao != 0);
    }

    private void runAulas() {
        int opcao;

        do {
            showAulaMenu();
            opcao = entrada.digitarInteiro("Opcao: ");

            switch (opcao) {
                case 1:
                    sistema.cadastrarAula();
                    break;
                case 2:
                    sistema.listarAulas();
                    break;
                case 3:
                    sistema.listarProximasAulas();
                    break;
                case 4:
                    sistema.concluirAula();
                    break;
                case 5:
                    sistema.listarAulasConcluidas();
                    break;
                case 0:
                    break;
                default:
                    System.out.println("Opcao invalida!");
            }

        } while (opcao != 0);
    }

    private void runReservas() {
        int opcao;

        do {
            showReservaMenu();
            opcao = entrada.digitarInteiro("Opcao: ");

            switch (opcao) {
                case 1:
                    sistema.cadastrarReserva();
                    break;
                case 2:
                    sistema.listarReservas();
                    break;
                case 0:
                    break;
                default:
                    System.out.println("Opcao invalida!");
            }

        } while (opcao != 0);
    }

    private void showMenu() {
        System.out.println("\n=== FORCA LIVRE ===");
        System.out.println("1 - Gerenciar planos");
        System.out.println("2 - Gerenciar alunos");
        System.out.println("3 - Gerenciar modalidades");
        System.out.println("4 - Gerenciar instrutores");
        System.out.println("5 - Gerenciar salas");
        System.out.println("6 - Gerenciar aulas");
        System.out.println("7 - Gerenciar reservas");
        System.out.println("0 - Sair");
    }

    private void showPlanoMenu() {
        System.out.println("\n=== GERENCIAR PLANOS ===");
        System.out.println("1 - Cadastrar plano");
        System.out.println("2 - Listar planos");
        System.out.println("0 - Voltar");
    }

    private void showAlunoMenu() {
        System.out.println("\n=== GERENCIAR ALUNOS ===");
        System.out.println("1 - Cadastrar aluno");
        System.out.println("2 - Listar alunos");
        System.out.println("3 - Listar alunos com plano ativo");
        System.out.println("4 - Listar alunos com plano vencido");
        System.out.println("5 - Renovar plano");
        System.out.println("6 - Relatório de reservas por aluno");
        System.out.println("0 - Voltar");
    }

    private void showModalidadeMenu() {
        System.out.println("\n=== GERENCIAR MODALIDADES ===");
        System.out.println("1 - Cadastrar modalidade");
        System.out.println("2 - Listar modalidades");
        System.out.println("3 - Relatório de aulas por modalidade");
        System.out.println("0 - Voltar");
    }

    private void showInstrutorMenu() {
        System.out.println("\n=== GERENCIAR INSTRUTORES ===");
        System.out.println("1 - Cadastrar instrutor");
        System.out.println("2 - Listar instrutores");
        System.out.println("0 - Voltar");
    }

    private void showSalaMenu() {
        System.out.println("\n=== GERENCIAR SALAS ===");
        System.out.println("1 - Cadastrar sala");
        System.out.println("2 - Listar salas");
        System.out.println("0 - Voltar");
    }

    private void showAulaMenu() {
        System.out.println("\n=== GERENCIAR AULAS ===");
        System.out.println("1 - Cadastrar aula");
        System.out.println("2 - Listar aulas");
        System.out.println("3 - Listar próximas aulas");
        System.out.println("4 - Concluir aula");
        System.out.println("5 - Relatório aulas concluídas");
        System.out.println("0 - Voltar");
    }

    private void showReservaMenu() {
        System.out.println("\n=== GERENCIAR RESERVAS ===");
        System.out.println("1 - Cadastrar reserva");
        System.out.println("2 - Listar reservas");
        System.out.println("0 - Voltar");
    }

}
