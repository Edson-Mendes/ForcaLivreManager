package trabalhoPoo;

import trabalhoPoo.domain.Sala;
import trabalhoPoo.exception.ArquivoException;
import trabalhoPoo.exception.CriarRecursoException;

import java.time.DateTimeException;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Scanner;

public class Main {

    private static Scanner entrada = new Scanner(System.in);
    private static Sistema sistema;

    public static void main(String[] args) {
        try {
            sistema = new Sistema();
            menu();
        } catch (ArquivoException exception) {
            System.out.printf("Falha no sistema, mensagem: %s%n", exception.getMessage());
            System.out.println("Encerrando programa...");
        }
    }

    // Menu
    public static void menu() {
        int opcao;

        do {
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

            opcao = entradaInteiro("Opcao: ");

            switch (opcao) {
                case 1:
                    cadastrarPlano();
                    break;
                case 2:
                    cadastrarAluno();
                    break;
                case 3:
                    cadastrarModalidade();
                    break;
                case 4:
                    cadastrarInstrutor();
                    break;
                case 5:
                    cadastrarSala();
                    break;
                case 6:
                    cadastrarAula();
                    break;
                case 7:
                    cadastrarReserva();
                    break;
                case 8:
                    concluirAula();
                    break;
                case 9:
                    listar();
                    break;
                case 0:
                    System.out.println("Encerrando...");
                    break;
                default:
                    System.out.println("Opcao invalida!");
            }

        } while (opcao != 0);
    }

    // Cad plano
    public static void cadastrarPlano() {
        String nome = entradaTexto("Nome do plano: ");
        int duracao = entradaInteiro("Duracao em dias: ");

        try {
            Plano plano = new Plano(sistema.listarPlanos().size() + 1, nome, duracao);
            sistema.cadPlano(plano);

            System.out.println("Plano cadastrado!");
        } catch (CriarRecursoException exception) {
            System.out.printf("Erro: %s%n", exception.getMessage());
            // TODO: Registrar o erro em um arquivo de logs.
            // Nome abaixo apenas de exemplo
            // LogService.cadastrarErro(exception);
        }
    }

    // Cad aluno
    public static void cadastrarAluno() {

        // vrf planos
        if (sistema.listarPlanos().isEmpty()) {
            System.out.println("Cadastre um plano primeiro!");
            return;
        }

        String nome = entradaTexto("Nome do aluno: ");

        // Lista planos
        for (Plano plano : sistema.listarPlanos()) {
            System.out.println(plano.getId() + " - " + plano.getNome());
        }

        int id = entradaInteiro("ID do plano: ");

        // Busca plano
        Plano plano = sistema.buscarPlano(id);

        if (plano == null) {
            System.out.println("Plano nao encontrado!");
            return;
        }

        try {
            Aluno aluno = new Aluno(sistema.listarAlunos().size() + 1, nome, plano, LocalDate.now());
            sistema.cadAluno(aluno);

            System.out.println("Aluno cadastrado!");
        } catch (CriarRecursoException exception) {
            System.out.printf("Erro: %s%n", exception.getMessage());
            // TODO: Registrar o erro em um arquivo de logs.
        }
    }

    // Cad modalidade
    public static void cadastrarModalidade() {
        String nome = entradaTexto("Nome da modalidade: ");
        String descricao = entradaTexto("Descricao: ");

        try {
            Modalidade modalidade = new Modalidade(sistema.listarModalidades().size() + 1, nome, descricao);
            sistema.cadModalidade(modalidade);

            System.out.println("Modalidade cadastrada!");
        } catch (CriarRecursoException exception) {
            System.out.printf("Erro: %s%n", exception.getMessage());
            // TODO: Registrar o erro em um arquivo de logs.
        }
    }

    // Cad instrutor
    public static void cadastrarInstrutor() {
        String nome = entradaTexto("Nome do instrutor: ");

        try {
            Instrutor instrutor = new Instrutor(nome, sistema.listarInstrutores().size() + 1);
            sistema.cadInstrutor(instrutor);

            System.out.println("Instrutor cadastrado!");
        } catch (CriarRecursoException exception) {
            System.out.printf("Erro: %s%n", exception.getMessage());
            // TODO: Registrar o erro em um arquivo de logs.
        }
    }

    // Cad Sala
    public static void cadastrarSala() {
        String nome = entradaTexto("Nome da sala: ");

        try {
            Sala sala = new Sala(sistema.listarSalas().size() + 1, nome );
            sistema.cadSala(sala);

            System.out.println("Sala cadastrada!");
        } catch (CriarRecursoException exception) {
            System.out.printf("Erro: %s%n", exception.getMessage());
            // TODO: Registrar o erro em um arquivo de logs.
        }
    }

    // Cad aula
    public static void cadastrarAula() {

        // Verifica
        if (sistema.listarModalidades().isEmpty() ||
            sistema.listarInstrutores().isEmpty() ||
            sistema.listarSalas().isEmpty()) {
            System.out.println("Cadastre modalidades, instrutores e salas primeiro!");
            return;
        }

        // Lista 
        System.out.println("\nModalidades:");
        for (Modalidade modalidade : sistema.listarModalidades()) {
            System.out.println(modalidade.getId() + " - " + modalidade.getNome());
        }

        int idModalidade = entradaInteiro("ID da modalidade: ");

        // Busca modalidde
        Modalidade modalidade = sistema.buscarModalidade(idModalidade);

        if (modalidade == null) {
            System.out.println("Modalidade nao encontrada!");
            return;
        }

        // Lista instrutores
        System.out.println("\nInstrutores:");
        for (Instrutor instrutor : sistema.listarInstrutores()) {
            System.out.println(instrutor.getId() + " - " + instrutor.getNome());
        }

        int idInstrutor = entradaInteiro("ID do instrutor: ");

        // Busca instrutor
        Instrutor instrutor = sistema.buscarInstrutor(idInstrutor);
        // TODO: Validar se o instrutor tem outra aula no mesmo horário
        if (instrutor == null) {
            System.out.println("Instrutor nao encontrado!");
            return;
        }

        // Lista salas
        System.out.println("\nSalas:");
        for (Sala sala : sistema.listarSalas()) {
            System.out.println(sala);
        }
        int idSala = entradaInteiro("ID da sala: ");
        Sala sala = sistema.buscarSala(idSala);
        if (sala == null) {
            System.out.println("Sala não encontrada!");
            return;
        }

        // Data e horario
        int ano = entradaInteiro("Ano: ");
        int mes = entradaInteiro("Mes: ");
        int dia = entradaInteiro("Dia: ");
        int hora = entradaInteiro("Hora: ");
        int duracaoHoras = entradaInteiro("Duração (horas): ");
        // Capacidade
        int capacidade = entradaInteiro("Capacidade: ");

        try {
            LocalDateTime horario = LocalDateTime.of(ano, mes, dia, hora, 0);
            if (LocalDateTime.now().isAfter(horario)) {
                System.out.println("Horário não deve ser anterior ao atual!");
                return;
            }
            // Cria aula
            Aula aula = new Aula(sistema.listarAulas().size() + 1, sala, modalidade, instrutor, horario, duracaoHoras, capacidade, false);

            sistema.cadAula(aula);
        } catch (CriarRecursoException exception) {
            System.out.printf("Erro: %s%n", exception.getMessage());
            // TODO: Registrar o erro em um arquivo de logs.
        } catch (DateTimeException expection) {
            System.out.println("Valor inválido para horario da aula");
        }
    }

    private static void cadastrarReserva() {
        if (sistema.listarAulas().isEmpty() || sistema.listarAlunos().isEmpty()) {
            System.out.println("Cadastre aulas e alunos primeiro!");
            return;
        }
        System.out.println("\nAlunos:");
        for (Aluno aluno : sistema.listarAlunosAtivos()) {
            System.out.println(aluno.getId() + " - " + aluno.getNome());
        }

        int idAluno = entradaInteiro("ID da aluno: ");
        Aluno aluno = sistema.buscarAluno(idAluno);

        if (aluno == null) {
            System.out.println("Aluno não encontrado!");
            return;
        }
        if (!aluno.getContrato().isAtivo()) {
            System.out.printf("Plano do aluno %s está VENCIDO%n", aluno.getNome());
            return;
        }

        System.out.println("\nAulas:");
        for (Aula aula : sistema.listarAulasDisponiveis()) {
            System.out.printf("%s - Vagas: %d%n", aula, sistema.contarVagas(aula));
        }

        int idAula = entradaInteiro("ID da aula: ");
        Aula aula = sistema.buscarAula(idAula);
        if (aula == null || aula.isConcluido()) {
            System.out.println("Aula não encontrada!");
            return;
        }
        if (sistema.contarVagas(aula) == 0) {
            System.out.println("Essa aula não possui vagas!");
            return;
        }

        if (sistema.existeReserva(aluno, aula)) {
            System.out.printf("%s já possui reserva para o mesmo horário!%n", aluno.getNome());
            return;
        }

        try {
            Reserva reserva = new Reserva(sistema.listarReservas().size() + 1, aluno, aula);
            sistema.cadReserva(reserva);
            System.out.println("Reserva cadastrada!");
        } catch (CriarRecursoException exception) {
            System.out.printf("Erro: %s%n", exception.getMessage());
            // TODO: Registrar o erro em um arquivo de logs.
        }
    }

    public static void listar() {

        // Planos
        System.out.println("\n=== PLANOS ===");
        for (Plano plano : sistema.listarPlanos()) {
            System.out.println(plano.getId() + " - " + plano.getNome() + " - " + plano.getDuracao() + " dias");
        }

        // Alunos
        System.out.println("\n=== ALUNOS ===");
        for (Aluno aluno : sistema.listarAlunos()) {
            System.out.println(aluno);
        }

        // Modalidades
        System.out.println("\n=== MODALIDADES ===");
        for (Modalidade modalidade : sistema.listarModalidades()) {
            System.out.println(modalidade.getId() + " - " + modalidade.getNome() + " - " + modalidade.getDescricao());
        }

        // Instrutores
        System.out.println("\n=== INSTRUTORES ===");
        for (Instrutor instrutor : sistema.listarInstrutores()) {
            System.out.println(instrutor.getId() + " - " + instrutor.getNome());
        }

        // Salas
        System.out.println("\n=== SALAS ===");
        for (Sala sala : sistema.listarSalas()) {
            System.out.println(sala);
        }

        // Aulas
        System.out.println("\n=== AULAS ===");
        for (Aula aula : sistema.listarAulas()) {
            System.out.printf("%s - reservas: %d%n", aula.toString(), sistema.contarReservas(aula));
        }

        // Reservas
        System.out.println("\n=== RESERVAS ===");
        for (Reserva reserva : sistema.listarReservas()) {
            System.out.println(reserva);
        }
    }

    public static void concluirAula() {
        if (sistema.listarAulasParaConcluir().isEmpty()) {
            System.out.println("Nenhuma aula disponível para conclusão!");
            return;
        }

        System.out.println("\nAulas disponíveis para conclusão:");
        for (Aula aula : sistema.listarAulasParaConcluir()) {
            System.out.println(aula.getId() + " - " + aula.getModalidade().getNome() + " - " + aula.getHorario());
        }
        int idAula = entradaInteiro("ID da aula: ");

        Aula aula = sistema.buscarAula(idAula);
        if (aula == null || !aula.podeSerConcluida()) {
            System.out.println("Aula não encontrada!");
            return;
        }

        List<Reserva> aulaReservas = sistema.listarReservas().stream()
            .filter(reserva -> reserva.getAula().equals(aula)).toList();

        System.out.println("\nReservas:");
        for (Reserva reserva : aulaReservas) {
            String resposta = entradaSimNao("%s está presente? (s/n): ".formatted(reserva.getAluno().getNome()));
            if (resposta.equalsIgnoreCase("s"))
                reserva.registrarPresenca();
        }
        aula.concluir();
        sistema.atualizarAulas();
    }

    /**
     * Solicita entrada de texto do usuário.
     * Se entrada do usuário vazio ou em branco é solicitado a entrada novamente.
     */
    private static String entradaTexto(String rotulo) {
        String texto = null;
        do {
            System.out.print(rotulo);
            texto = entrada.nextLine();
        } while (isTextoInvalido(texto));
        return texto;
    }

    /**
     * Solicita entrada de inteiro do usuário.
     * Se entrada não puder ser parseada para int é solicitado a entrada novamente.
     */
    private static int entradaInteiro(String rotulo) {
        do {
            System.out.print(rotulo);
            String texto = entrada.nextLine();
            try {
                int valor = Integer.parseInt(texto);
                return valor;
            } catch (NumberFormatException exception) {
                System.out.println("   Entrada inválida, digite novamente");
            }
        } while (true);
    }

    private static String entradaSimNao(String rotulo) {
        String texto = null;
        do {
            System.out.print(rotulo);
            texto = entrada.nextLine();
        } while (isTextoInvalido(texto) || isSimNaoInvalido(texto));
        return texto;
    }

    private static boolean isTextoInvalido(String texto) {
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
