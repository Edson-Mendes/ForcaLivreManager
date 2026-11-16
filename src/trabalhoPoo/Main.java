
package trabalhoPoo;
import java.util.Scanner;
import java.time.LocalDateTime;

public class Main {

    static Scanner entrada = new Scanner(System.in);
    static Sistema sistema = new Sistema();

    public static void main(String[] args) {
        menu();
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
            System.out.println("5 - Cadastrar aula");
            System.out.println("6 - Listar cadastros");
            System.out.println("0 - Sair");

            System.out.print("Opcao: ");
            opcao = entrada.nextInt();
            entrada.nextLine();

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
                    cadastrarAula();
                    break;
                case 6:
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
        System.out.print("Nome do plano: ");
        String nome = entrada.nextLine();

        System.out.print("Duracao em dias: ");
        int duracao = entrada.nextInt();
        entrada.nextLine();

        // Validacao
        if (duracao <= 0) {
            System.out.println("Duracao invalida!");
            return;
        }

        Plano plano = new Plano(sistema.listarPlanos().size() + 1, nome, duracao);
        sistema.cadPlano(plano);

        System.out.println("Plano cadastrado!");
    }

    // Cad aluno
    public static void cadastrarAluno() {

        // vrf planos
        if (sistema.listarPlanos().isEmpty()) {
            System.out.println("Cadastre um plano primeiro!");
            return;
        }

        System.out.print("Nome do aluno: ");
        String nome = entrada.nextLine();

        // Lista planos
        for (Plano plano : sistema.listarPlanos()) {
            System.out.println(plano.getId() + " - " + plano.getNome());
        }

        System.out.print("ID do plano: ");
        int id = entrada.nextInt();
        entrada.nextLine();

        // Busca plano
        Plano plano = sistema.buscarPlano(id);

        if (plano == null) {
            System.out.println("Plano nao encontrado!");
            return;
        }

        Aluno aluno = new Aluno(sistema.listarAlunos().size() + 1, nome, plano);
        sistema.cadAluno(aluno);

        System.out.println("Aluno cadastrado!");
    }

    // Cad modalidade
    public static void cadastrarModalidade() {
        System.out.print("Nome da modalidade: ");
        String nome = entrada.nextLine();

        System.out.print("Descricao: ");
        String descricao = entrada.nextLine();

        Modalidade modalidade = new Modalidade(sistema.listarModalidades().size() + 1, nome, descricao);
        sistema.cadModalidade(modalidade);

        System.out.println("Modalidade cadastrada!");
    }

    // Cad instrutor
    public static void cadastrarInstrutor() {
        System.out.print("Nome do instrutor: ");
        String nome = entrada.nextLine();

        Instrutor instrutor = new Instrutor(nome, sistema.listarInstrutores().size() + 1);
        sistema.cadInstrutor(instrutor);

        System.out.println("Instrutor cadastrado!");
    }

    // Cad aula
    public static void cadastrarAula() {

        // Verifica
        if (sistema.listarModalidades().isEmpty() || sistema.listarInstrutores().isEmpty()) {
            System.out.println("Cadastre modalidades e instrutores primeiro!");
            return;
        }

        // Lista 
        System.out.println("\nModalidades:");
        for (Modalidade modalidade : sistema.listarModalidades()) {
            System.out.println(modalidade.getId() + " - " + modalidade.getNome());
        }

        System.out.print("ID da modalidade: ");
        int idModalidade = entrada.nextInt();

        // Busca modalidde
        Modalidade modalidade = sistema.buscarModalidade(idModalidade);

        if (modalidade == null) {
            System.out.println("Modalidade nao encontrada!");
            entrada.nextLine();
            return;
        }

        // Lista instrutores
        System.out.println("\nInstrutores:");
        for (Instrutor instrutor : sistema.listarInstrutores()) {
            System.out.println(instrutor.getID() + " - " + instrutor.getNome());
        }

        System.out.print("ID do instrutor: ");
        int idInstrutor = entrada.nextInt();

        // Busca instrutor
        Instrutor instrutor = sistema.buscarInstrutor(idInstrutor);

        if (instrutor == null) {
            System.out.println("Instrutor nao encontrado!");
            entrada.nextLine();
            return;
        }

        // Data e horario
        System.out.print("Ano: ");
        int ano = entrada.nextInt();

        System.out.print("Mes: ");
        int mes = entrada.nextInt();

        System.out.print("Dia: ");
        int dia = entrada.nextInt();

        System.out.print("Hora: ");
        int hora = entrada.nextInt();

        System.out.print("Minuto: ");
        int minuto = entrada.nextInt();

        // Capacidade
        System.out.print("Capacidade: ");
        int capacidade = entrada.nextInt();
        entrada.nextLine();

        if (capacidade <= 0) {
            System.out.println("Capacidade invalida!");
            return;
        }

        LocalDateTime horario = LocalDateTime.of(ano, mes, dia, hora, minuto);

        // Cria aula
        Aula aula = new Aula(sistema.listarAulas().size() + 1, modalidade, instrutor, horario, capacidade);
        sistema.cadAula(aula);

        System.out.println("Aula cadastrada!");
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
            System.out.println(aluno.getID() + " - " + aluno.getNome() + " - Plano: " + aluno.getPlano().getNome());
        }

        // Modalidades
        System.out.println("\n=== MODALIDADES ===");
        for (Modalidade modalidade : sistema.listarModalidades()) {
            System.out.println(modalidade.getId() + " - " + modalidade.getNome() + " - " + modalidade.getDescricao());
        }

        // Instrutores
        System.out.println("\n=== INSTRUTORES ===");
        for (Instrutor instrutor : sistema.listarInstrutores()) {
            System.out.println(instrutor.getID() + " - " + instrutor.getNome());
        }

        // Aulas
        System.out.println("\n=== AULAS ===");
        for (Aula aula : sistema.listarAulas()) {
            System.out.println(aula.getId() + " - " + aula.getModalidade().getNome() + " - " + aula.getInstrutor().getNome() + " - " + aula.getHorario() + " - Capacidade: " + aula.getCapacidade());
        }
    }
}
