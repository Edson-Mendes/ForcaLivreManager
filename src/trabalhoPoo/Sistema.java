
package trabalhoPoo;

import trabalhoPoo.domain.*;
import trabalhoPoo.exception.CriarRecursoException;
import trabalhoPoo.service.*;

import java.time.DateTimeException;
import java.time.Duration;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

public class Sistema {

    private final Entrada entrada;
    private final PlanoService planoService;
    private final AlunoService alunoService;
    private final ModalidadeService modalidadeService;
    private final InstrutorService instrutorService;
    private final SalaService salaService;
    private final AulaService aulaService;
    private final ReservaService reservaService;

    public Sistema() {
        this.entrada = Entrada.getInstance();
        this.planoService = new PlanoService();
        this.alunoService = new AlunoService(planoService);
        this.modalidadeService = new ModalidadeService();
        this.instrutorService = new InstrutorService();
        this.salaService = new SalaService();
        this.aulaService = new AulaService(modalidadeService, instrutorService, salaService);
        this.reservaService = new ReservaService(aulaService, alunoService);
    }

    public void cadastrarPlano() {
        String nome = entrada.digitarTexto("Nome do plano: ");
        int duracao = entrada.digitarInteiro("Duracao em dias: ");

        try {
            Plano plano = new Plano(planoService.listarPlanos().size() + 1, nome, duracao);
            planoService.cadastrarPlano(plano);

            System.out.println("Plano cadastrado com sucesso!");
        } catch (CriarRecursoException exception) {
            System.out.printf("Erro: %s%n", exception.getMessage());
            // TODO: Registrar o erro em um arquivo de logs.
            // Nome abaixo apenas de exemplo
            // LogService.cadastrarErro(exception);
        }
    }

    public void cadastrarAluno() {
        // vrf planos
        if (planoService.listarPlanos().isEmpty()) {
            System.out.println("Cadastre um plano primeiro!");
            return;
        }

        String nome = entrada.digitarTexto("Nome do aluno: ");

        // Lista planos
        for (Plano plano : planoService.listarPlanos()) {
            System.out.println(plano.getId() + " - " + plano.getNome());
        }

        int id = entrada.digitarInteiro("ID do plano: ");

        // Busca plano
        Plano plano = planoService.buscarPlano(id);

        if (plano == null) {
            System.out.println("Plano nao encontrado!");
            return;
        }

        try {
            Aluno aluno = new Aluno(alunoService.listarAlunos().size() + 1, nome, plano, LocalDate.now());
            alunoService.cadastrarAluno(aluno);

            System.out.println("Aluno cadastrado com sucesso!");
        } catch (CriarRecursoException exception) {
            System.out.printf("Erro: %s%n", exception.getMessage());
            // TODO: Registrar o erro em um arquivo de logs.
        }
    }

    public void cadastrarModalidade() {
        String nome = entrada.digitarTexto("Nome da modalidade: ");
        String descricao = entrada.digitarTexto("Descricao: ");

        try {
            Modalidade modalidade = new Modalidade(modalidadeService.listarModalidades().size() + 1, nome, descricao);
            modalidadeService.cadastrarModalidade(modalidade);

            System.out.println("Modalidade cadastrada com sucesso!");
        } catch (CriarRecursoException exception) {
            System.out.printf("Erro: %s%n", exception.getMessage());
            // TODO: Registrar o erro em um arquivo de logs.
        }
    }

    public void cadastrarInstrutor() {
        String nome = entrada.digitarTexto("Nome do instrutor: ");

        try {
            Instrutor instrutor = new Instrutor(nome, instrutorService.listarInstrutores().size() + 1);
            instrutorService.cadastrarInstrutor(instrutor);

            System.out.println("Instrutor(a) cadastrado(a) com sucesso!");
        } catch (CriarRecursoException exception) {
            System.out.printf("Erro: %s%n", exception.getMessage());
            // TODO: Registrar o erro em um arquivo de logs.
        }
    }

    public void cadastrarSala() {
        String nome = entrada.digitarTexto("Nome da sala: ");

        try {
            Sala sala = new Sala(salaService.listarSalas().size() + 1, nome);
            salaService.cadastrarSala(sala);

            System.out.println("Sala cadastrada com sucesso!");
        } catch (CriarRecursoException exception) {
            System.out.printf("Erro: %s%n", exception.getMessage());
            // TODO: Registrar o erro em um arquivo de logs.
        }
    }

    public void cadastrarAula() {
        // Verifica
        if (modalidadeService.listarModalidades().isEmpty() ||
            instrutorService.listarInstrutores().isEmpty() ||
            salaService.listarSalas().isEmpty()) {
            System.out.println("Cadastre modalidades, instrutores e salas primeiro!");
            return;
        }

        // Lista
        System.out.println("\nModalidades:");
        for (Modalidade modalidade : modalidadeService.listarModalidades()) {
            System.out.println(modalidade.getId() + " - " + modalidade.getNome());
        }

        int idModalidade = entrada.digitarInteiro("ID da modalidade: ");

        // Busca modalidde
        Modalidade modalidade = modalidadeService.buscarModalidade(idModalidade);

        if (modalidade == null) {
            System.out.println("Modalidade nao encontrada!");
            return;
        }

        // Lista instrutores
        System.out.println("\nInstrutores:");
        for (Instrutor instrutor : instrutorService.listarInstrutores()) {
            System.out.println(instrutor.getId() + " - " + instrutor.getNome());
        }

        int idInstrutor = entrada.digitarInteiro("ID do instrutor: ");

        // Busca instrutor
        Instrutor instrutor = instrutorService.buscarInstrutor(idInstrutor);
        // TODO: Validar se o instrutor tem outra aula no mesmo horário
        if (instrutor == null) {
            System.out.println("Instrutor nao encontrado!");
            return;
        }

        // Lista salas
        System.out.println("\nSalas:");
        for (Sala sala : salaService.listarSalas()) {
            System.out.println(sala);
        }
        int idSala = entrada.digitarInteiro("ID da sala: ");
        Sala sala = salaService.buscarSala(idSala);
        if (sala == null) {
            System.out.println("Sala não encontrada!");
            return;
        }

        // Data e horario
        int ano = entrada.digitarInteiro("Ano: ");
        int mes = entrada.digitarInteiro("Mes: ");
        int dia = entrada.digitarInteiro("Dia: ");
        int hora = entrada.digitarInteiro("Hora: ");
        int duracaoHoras = entrada.digitarInteiro("Duração (horas): ");
        // Capacidade
        int capacidade = entrada.digitarInteiro("Capacidade: ");

        try {
            LocalDateTime horario = LocalDateTime.of(ano, mes, dia, hora, 0);
            if (LocalDateTime.now().isAfter(horario)) {
                System.out.println("Horário não deve ser anterior ao atual!");
                return;
            }
            // Cria aula
            Aula aula = new Aula(aulaService.listarAulas().size() + 1, sala, modalidade, instrutor, horario, duracaoHoras, capacidade, false);

            aulaService.cadastrarAula(aula);
            System.out.println("Aula cadastrada com sucesso!");
        } catch (CriarRecursoException exception) {
            System.out.printf("Erro: %s%n", exception.getMessage());
            // TODO: Registrar o erro em um arquivo de logs.
        } catch (DateTimeException expection) {
            System.out.println("Valor inválido para horario da aula");
        }
    }

    public void cadastrarReserva() {
        if (aulaService.listarAulas().isEmpty() || alunoService.listarAlunos().isEmpty()) {
            System.out.println("Cadastre aulas e alunos primeiro!");
            return;
        }
        System.out.println("\nAlunos:");
        for (Aluno aluno : alunoService.listarAlunosAtivos()) {
            System.out.println(aluno.getId() + " - " + aluno.getNome());
        }

        int idAluno = entrada.digitarInteiro("ID da aluno: ");
        Aluno aluno = alunoService.buscarAluno(idAluno);

        if (aluno == null) {
            System.out.println("Aluno não encontrado!");
            return;
        }
        if (!aluno.getContrato().isAtivo()) {
            System.out.printf("Plano do aluno %s está VENCIDO%n", aluno.getNome());
            return;
        }

        System.out.println("\nAulas:");
        for (Aula aula : aulaService.listarAulasDisponiveis()) {
            System.out.printf("%s - Vagas: %d%n", aula, reservaService.contarVagas(aula));
        }

        int idAula = entrada.digitarInteiro("ID da aula: ");
        Aula aula = aulaService.buscarAula(idAula);
        if (aula == null || aula.isConcluido()) {
            System.out.println("Aula não encontrada!");
            return;
        }
        if (reservaService.contarVagas(aula) == 0) {
            System.out.println("Essa aula não possui vagas!");
            return;
        }

        if (reservaService.existeReserva(aluno, aula)) {
            System.out.printf("%s já possui reserva para o mesmo horário!%n", aluno.getNome());
            return;
        }

        try {
            Reserva reserva = new Reserva(reservaService.listarReservas().size() + 1, aluno, aula);
            reservaService.cadastrarReserva(reserva);
            System.out.println("Reserva cadastrada com sucesso!");
        } catch (CriarRecursoException exception) {
            System.out.printf("Erro: %s%n", exception.getMessage());
            // TODO: Registrar o erro em um arquivo de logs.
        }
    }

    public void concluirAula() {
        if (aulaService.listarAulasParaConcluir().isEmpty()) {
            System.out.println("Nenhuma aula disponível para conclusão!");
            return;
        }

        System.out.println("\nAulas disponíveis para conclusão:");
        for (Aula aula : aulaService.listarAulasParaConcluir()) {
            System.out.println(aula.getId() + " - " + aula.getModalidade().getNome() + " - " + aula.getHorario());
        }
        int idAula = entrada.digitarInteiro("ID da aula: ");

        Aula aula = aulaService.buscarAula(idAula);
        if (aula == null || !aula.podeSerConcluida()) {
            System.out.println("Aula não encontrada!");
            return;
        }

        List<Reserva> aulaReservas = reservaService.listarReservas().stream()
            .filter(reserva -> reserva.getAula().equals(aula)).toList();

        System.out.println("\nReservas:");
        for (Reserva reserva : aulaReservas) {
            String resposta = entrada.digitarSimNao("%s está presente? (s/n): ".formatted(reserva.getAluno().getNome()));
            if (resposta.equalsIgnoreCase("s"))
                reserva.registrarPresenca();
        }
        aula.concluir();
        reservaService.atualizarReservas();
        aulaService.atualizarAulas();
    }

    public void listarPlanos() {
        // Planos
        System.out.println("\n=== PLANOS ===");
        for (Plano plano : planoService.listarPlanos()) {
            System.out.println(plano.getId() + " - " + plano.getNome() + " - " + plano.getDuracao() + " dias");
        }
    }

    public void listarAlunos() {
        // Alunos
        System.out.println("\n=== ALUNOS ===");
        for (Aluno aluno : alunoService.listarAlunos()) {
            System.out.println(aluno);
        }
    }

    public void listarAlunosAtivos() {
        // Alunos
        System.out.println("\n=== ALUNOS COM PLANO ATIVO ===");
        for (Aluno aluno : alunoService.listarAlunosAtivos()) {
            System.out.println(aluno);
        }
    }

    public void listarAlunosVencido() {
        System.out.println("\n=== ALUNOS COM PLANO VENCIDO ===");
        for (Aluno aluno : alunoService.listarAlunosVencidos()) {
            System.out.println(aluno);
        }
    }

    public void listarModalidades() {
        // Modalidades
        System.out.println("\n=== MODALIDADES ===");
        for (Modalidade modalidade : modalidadeService.listarModalidades()) {
            System.out.println(modalidade.getId() + " - " + modalidade.getNome() + " - " + modalidade.getDescricao());
        }
    }

    public void listarInstrutores() {
        // Instrutores
        System.out.println("\n=== INSTRUTORES ===");
        for (Instrutor instrutor : instrutorService.listarInstrutores()) {
            System.out.println(instrutor.getId() + " - " + instrutor.getNome());
        }
    }

    public void listarSalas() {
        // Salas
        System.out.println("\n=== SALAS ===");
        for (Sala sala : salaService.listarSalas()) {
            System.out.println(sala);
        }
    }

    public void listarAulas() {
        // Aulas
        System.out.println("\n=== TODAS AS AULAS ===");
        for (Aula aula : aulaService.listarAulas()) {
            System.out.printf("%s - reservas: %d%n", aula.toString(), reservaService.contarReservas(aula));
        }
    }

    public void listarAulasConcluidas() {
        // Aulas
        System.out.println("\n=== AULAS CONCLUÍDAS ===");
        List<Aula> aulas = aulaService.listarAulasConcluidas();
        if (aulas.isEmpty()) {
            System.out.println("\tNenhuma aula concluída!");
        } else {
            for (Aula aula : aulas) {
                long reservas = reservaService.contarReservas(aula);
                long faltas = reservas - reservaService.contarPresentes(aula);
                System.out.printf("%s - Reservas: %d, Faltas: %d%n", aula.toString(), reservas, faltas);
            }
        }
    }

    public void listarProximasAulas() {
        System.out.println("\n=== PRÓXIMAS AULAS ===");
        List<Aula> aulas = aulaService.listarProximasAulas();
        if (aulas.isEmpty()) {
            System.out.println("\tNenhuma aula agendada!");
        } else {
            for (Aula aula : aulas) {
                Duration duration = Duration.between(LocalDateTime.now(), aula.getHorario());
                System.out.printf("%s%n", aula);
                System.out.printf("\tVagas: %d%n", reservaService.contarVagas(aula));
                System.out.printf("\tTempo até a aula: %d hora(s)%n%n", duration.toHours());
            }
        }
    }

    public void listarReservas() {
        // Reservas
        System.out.println("\n=== RESERVAS ===");
        for (Reserva reserva : reservaService.listarReservas()) {
            System.out.println(reserva);
        }
    }

    public void renovarPlano() {
        System.out.println("\nAlunos:");
        for (Aluno aluno : alunoService.listarAlunos()) {
            System.out.println(aluno.getResumo());
        }

        int idAluno = entrada.digitarInteiro("ID da aluno: ");
        Aluno aluno = alunoService.buscarAluno(idAluno);

        if (aluno == null) {
            System.out.println("Aluno não encontrado!");
            return;
        }

        // Lista planos
        for (Plano plano : planoService.listarPlanos()) {
            System.out.println(plano.getId() + " - " + plano.getNome());
        }

        int id = entrada.digitarInteiro("ID do plano: ");

        // Busca plano
        Plano plano = planoService.buscarPlano(id);

        if (plano == null) {
            System.out.println("Plano nao encontrado!");
            return;
        }
        alunoService.atualizarPlano(aluno, plano);
        System.out.println("Plano atualizado com sucesso!");
    }

    public void relatorioModalidade() {
        System.out.println("\n=== RELATÓRIO POR MODALIDADE ===");
        // Verifica
        if (modalidadeService.listarModalidades().isEmpty()) {
            System.out.println("Nenhuma modalidade cadastrada!");
            return;
        }
        for (Modalidade modalidade : modalidadeService.listarModalidades()) {
            List<Aula> aulas = aulaService.listarPorModalidade(modalidade);
            List<Aula> concluidos = aulas.stream().filter(Aula::isConcluido).toList();
            List<Aula> agendadas = aulas.stream().filter(aula -> !aula.isConcluido()).toList();
            System.out.printf("-- %s --%n", modalidade.getNome());
            System.out.println("Aulas concluídas:");
            if (concluidos.isEmpty())
                System.out.println("\tNenhuma aula concluída até o momento");
            else {
                for (Aula aula : concluidos) {
                    long reservas = reservaService.contarReservas(aula);
                    long presentes = reservaService.contarPresentes(aula);
                    System.out.printf("\t%s - Reservas: %d, Presentes: %d%n", aula.getResumo(), reservas, presentes);
                }
            }
            System.out.println("Aulas agendadas:");
            if (agendadas.isEmpty())
                System.out.println("\tNenhuma aula agendada até o momento");
            else {
                for (Aula aula : agendadas) {
                    long reservas = reservaService.contarReservas(aula);
                    System.out.printf("\t%s - Reservas: %d%n", aula.getResumo(), reservas);
                }
            }
            System.out.println();
        }
    }

    public void relatorioAluno() {
        System.out.println("\n=== RELATÓRIO DE RESERVAS POR ALUNO ===");
        // Verifica
        if (alunoService.listarAlunos().isEmpty()) {
            System.out.println("Nenhum aluno cadastrado!");
            return;
        }

        for (Aluno aluno : alunoService.listarAlunos()) {
            System.out.printf("-- %d - %s - %s --%n", aluno.getId(), aluno.getNome(), aluno.getContrato().getStatus());
            List<Reserva> reservas = reservaService.listarPorAluno(aluno);
            if (reservas.isEmpty()) {
                System.out.println("\tAluno não possui reservas");
            } else {
                long reservasFinalizadas = reservas.stream()
                    .filter(reserva -> reserva.getAula().isConcluido())
                    .count();
                long faltas = reservasFinalizadas - reservas.stream()
                    .filter(reserva -> reserva.getAula().isConcluido())
                    .filter(Reserva::isPresente)
                    .count();
                long reservasAtivas = reservas.size() - reservasFinalizadas;
                System.out.printf("\tTotal: %d, Reservas finalizadas: %d, Faltas: %d, Reservas ativas: %d%n",
                    reservas.size(),
                    reservasFinalizadas,
                    faltas,
                    reservasAtivas);
            }
            System.out.println();
        }
    }

}