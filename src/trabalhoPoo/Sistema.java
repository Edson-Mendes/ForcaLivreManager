
package trabalhoPoo;

import trabalhoPoo.domain.Sala;
import trabalhoPoo.exception.EscreverArquivoException;
import trabalhoPoo.exception.LerArquivoException;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class Sistema implements Gerenciavel {

    private static final Path PLANOS_FILE_PATH = Path.of("dados/planos.csv");
    private static final Path ALUNOS_FILE_PATH = Path.of("dados/alunos.csv");
    private static final Path MODALIDADES_FILE_PATH = Path.of("dados/modalidades.csv");
    private static final Path INSTRUTORES_FILE_PATH = Path.of("dados/instrutores.csv");
    private static final Path AULAS_FILE_PATH = Path.of("dados/aulas.csv");
    private static final Path RESERVAS_FILE_PATH = Path.of("dados/reservas.csv");
    private static final Path SALAS_FILE_PATH = Path.of("dados/salas.csv");
    private static final String PLANOS_HEADER = "ID;NOME;DURACAO";
    private static final String ALUNOS_HEADER = "ID;NOME;PLANO_ID;INICIO_PLANO";
    private static final String MODALIDADES_HEADER = "ID;NOME;DESCRICAO";
    private static final String INSTRUTORES_HEADER = "ID;NOME";
    private static final String AULAS_HEADER = "ID;HORARIO;DURACAO_HORAS;CAPACIDADE;MODALIDADE_ID;INSTRUTOR_ID;SALA_ID;CONCLUIDO";
    private static final String RESERVAS_HEADER = "ID;ALUNO_ID;AULA_ID;IS_PRESENTE";
    private static final String SALAS_HEADER = "ID;NOME";

    private final ArrayList<Aluno> alunos;
    private final ArrayList<Plano> planos;
    private final ArrayList<Modalidade> modalidades;
    private final ArrayList<Instrutor> instrutores;
    private final ArrayList<Aula> aulas;
    private final ArrayList<Reserva> reservas;
    private final List<Sala> salas;

    public Sistema() {
        this.planos = carregarPlanos();
        this.alunos = carregarAlunos();
        this.modalidades = carregarModalidades();
        this.instrutores = carregarInstrutores();
        this.salas = carregarSalas();
        this.aulas = carregarAulas();
        this.reservas = carregarReservas();
    }

    @Override
    public void cadAluno(Aluno aluno) {
        alunos.add(aluno);
        // TODO: Refatorar as escritas em arquivos para não ter código repetido.
        List<String> alunosCsv = Stream.concat(Stream.of(ALUNOS_HEADER), alunos.stream().map(Aluno::toCsv))
            .toList();
        try {
            Files.write(ALUNOS_FILE_PATH, alunosCsv, StandardCharsets.UTF_8);
        } catch (IOException e) {
            throw new EscreverArquivoException("Não foi possível salvar aluno: %s".formatted(e.getMessage()));
        }
    }

    @Override
    public void cadPlano(Plano plano) {
        planos.add(plano);
        List<String> planosCsv = Stream.concat(Stream.of(PLANOS_HEADER), planos.stream().map(Plano::toCsv))
            .toList();
        try {
            Files.write(PLANOS_FILE_PATH, planosCsv, StandardCharsets.UTF_8);
        } catch (IOException e) {
            throw new EscreverArquivoException("Não foi possível salvar aluno: %s".formatted(e.getMessage()));
        }
    }

    @Override
    public void cadModalidade(Modalidade modalidade) {
        modalidades.add(modalidade);
        List<String> modalidadesCsv = Stream.concat(
            Stream.of(MODALIDADES_HEADER), modalidades.stream().map(Modalidade::toCsv)).toList();
        try {
            Files.write(MODALIDADES_FILE_PATH, modalidadesCsv, StandardCharsets.UTF_8);
        } catch (IOException e) {
            throw new EscreverArquivoException("Não foi possível salvar aluno: %s".formatted(e.getMessage()));
        }
    }

    @Override
    public void cadInstrutor(Instrutor instrutor) {
        instrutores.add(instrutor);
        List<String> instrutoresCsv = Stream
            .concat(Stream.of(INSTRUTORES_HEADER), instrutores.stream().map(Instrutor::toCsv))
            .toList();
        try {
            Files.write(INSTRUTORES_FILE_PATH, instrutoresCsv, StandardCharsets.UTF_8);
        } catch (IOException e) {
            throw new EscreverArquivoException("Não foi possível salvar instrutor: %s".formatted(e.getMessage()));
        }
    }

    public void cadSala(Sala sala) {
        salas.add(sala);
        List<String> instrutoresCsv = Stream
            .concat(Stream.of(SALAS_HEADER), salas.stream().map(Sala::toCsv))
            .toList();
        try {
            Files.write(SALAS_FILE_PATH, instrutoresCsv, StandardCharsets.UTF_8);
        } catch (IOException e) {
            throw new EscreverArquivoException("Não foi possível salvar sala: %s".formatted(e.getMessage()));
        }
    }

    @Override
    public void cadAula(Aula aula) {
        for (Aula aulaSalva : aulas) {
            if (isAulasColidem(aula, aulaSalva)) {
                if (isSalasIguais(aula, aulaSalva)) {
                    System.out.println("Colisão de horário da sala! ");
                    System.out.printf("\tCom a aula: %s%n", aulaSalva);
                    return;
                }
                if (isInstrutoresIguais(aula, aulaSalva)) {
                    System.out.println("Colisão de horário do instrutor! ");
                    System.out.printf("\tCom a aula: %s%n", aulaSalva);
                    return;
                }
            }
        }

        aulas.add(aula);
        List<String> aulasCsv = Stream.concat(Stream.of(AULAS_HEADER), aulas.stream().map(Aula::toCsv))
            .toList();
        try {
            Files.write(AULAS_FILE_PATH, aulasCsv, StandardCharsets.UTF_8);
            System.out.println("Aula cadastrada!");
        } catch (IOException e) {
            throw new EscreverArquivoException("Não foi possível salvar aluno: %s".formatted(e.getMessage()));
        }
    }

    @Override
    public void cadReserva(Reserva reserva) {
        reservas.add(reserva);
        List<String> reservasCsv = Stream
            .concat(Stream.of(RESERVAS_HEADER), reservas.stream().map(Reserva::toCsv))
            .toList();
        try {
            Files.write(RESERVAS_FILE_PATH, reservasCsv, StandardCharsets.UTF_8);
        } catch (IOException e) {
            throw new EscreverArquivoException("Não foi possível salvar aluno: %s".formatted(e.getMessage()));
        }
    }

    @Override
    public ArrayList<Aluno> listarAlunos() {
        return alunos;
    }

    @Override
    public ArrayList<Plano> listarPlanos() {
        return planos;
    }

    @Override
    public ArrayList<Modalidade> listarModalidades() {
        return modalidades;
    }

    @Override
    public ArrayList<Instrutor> listarInstrutores() {
        return instrutores;
    }

    public List<Sala> listarSalas() {
        return this.salas;
    }

    @Override
    public ArrayList<Aula> listarAulas() {
        return aulas;
    }

    /**
     * Retorna lista de aulas que ainda não foram concluídas.
     */
    public List<Aula> listarAulasDisponiveis() {
        return aulas.stream().filter(aula -> !aula.isConcluido()).toList();
    }

    public List<Aula> listarAulasParaConcluir() {
        return aulas.stream().filter(Aula::podeSerConcluida).toList();
    }

    public ArrayList<Reserva> listarReservas() {
        return reservas;
    }

    public Plano buscarPlano(int id) {
        for (Plano plano : planos) {
            if (plano.getId() == id) {
                return plano;
            }
        }
        return null;
    }

    public Modalidade buscarModalidade(int id) {
        for (Modalidade modalidade : modalidades) {
            if (modalidade.getId() == id) {
                return modalidade;
            }
        }
        return null;
    }

    public Instrutor buscarInstrutor(int id) {
        for (Instrutor instrutor : instrutores) {
            if (instrutor.getId() == id) {
                return instrutor;
            }
        }
        return null;
    }

    public Aluno buscarAluno(int id) {
        for (Aluno aluno : alunos) {
            if (aluno.getId() == id) {
                return aluno;
            }
        }
        return null;
    }

    public Sala buscarSala(int id) {
        for (Sala sala : this.salas) {
            if (sala.getId() == id)
                return sala;
        }
        return null;
    }

    public Aula buscarAula(int id) {
        for (Aula aula : aulas) {
            if (aula.getId() == id) {
                return aula;
            }
        }
        return null;
    }

    public long contarReservas(Aula aula) {
        return this.reservas.stream().filter(reserva -> reserva.getAula().equals(aula))
            .count();
    }

    public long contarVagas(Aula aula) {
        return aula.getCapacidade() - this.contarReservas(aula);
    }

    public void atualizarAulas() {
        List<String> aulasCsv = Stream.concat(Stream.of(AULAS_HEADER), aulas.stream().map(Aula::toCsv))
            .toList();
        try {
            Files.write(AULAS_FILE_PATH, aulasCsv, StandardCharsets.UTF_8);
            atualizarReservas();
            System.out.println("Aula cadastrada!");
        } catch (IOException e) {
            throw new EscreverArquivoException("Não foi possível salvar aluno: %s".formatted(e.getMessage()));
        }
    }

    public void atualizarReservas() {
        List<String> reservasCsv = Stream
            .concat(Stream.of(RESERVAS_HEADER), reservas.stream().map(Reserva::toCsv))
            .toList();
        try {
            Files.write(RESERVAS_FILE_PATH, reservasCsv, StandardCharsets.UTF_8);
        } catch (IOException e) {
            throw new EscreverArquivoException("Não foi possível salvar aluno: %s".formatted(e.getMessage()));
        }
    }

    private ArrayList<Plano> carregarPlanos() {
        try {
            criarArquivo(PLANOS_FILE_PATH);
            // Arquivo planos.csv segue o padrão ID;NOME;DURACAO
            List<String> linhas = Files.readAllLines(PLANOS_FILE_PATH, StandardCharsets.UTF_8);
            return linhas.stream()
                .skip(1)
                .map(linha -> {
                    try {
                        String[] dados = linha.split(";");
                        int id = Integer.parseInt(dados[0]);
                        String nome = dados[1];
                        int duracao = Integer.parseInt(dados[2]);
                        return Optional.of(new Plano(id, nome, duracao));
                    } catch (Exception e) {
                        return Optional.<Plano>empty();
                    }
                })
                .filter(Optional::isPresent)
                .map(Optional::get)
                .collect(Collectors.toCollection(ArrayList::new));
        } catch (IOException e) {
            throw new LerArquivoException("Falha ao ler arquivo: %s".formatted(e.getMessage()));
        }
    }

    private ArrayList<Aluno> carregarAlunos() {
        try {
            criarArquivo(ALUNOS_FILE_PATH);
            // Arquivo alunos.csv segue o padrão ID;NOME;PLANO_ID
            List<String> linhas = Files.readAllLines(ALUNOS_FILE_PATH, StandardCharsets.UTF_8);
            return linhas.stream()
                .skip(1)
                .map(linha -> {
                    try {
                        String[] dados = linha.split(";");
                        int id = Integer.parseInt(dados[0]);
                        String nome = dados[1];
                        int planoId = Integer.parseInt(dados[2]);
                        Plano plano = buscarPlano(planoId);
                        LocalDate inicioPlano = LocalDate.parse(dados[3]);
                        return Optional.of(new Aluno(id, nome, plano, inicioPlano));
                    } catch (Exception e) {
                        return Optional.<Aluno>empty();
                    }
                })
                .filter(Optional::isPresent)
                .map(Optional::get)
                .collect(Collectors.toCollection(ArrayList::new));
        } catch (IOException e) {
            throw new LerArquivoException("Falha ao ler arquivo: %s".formatted(e.getMessage()));
        }
    }

    private ArrayList<Modalidade> carregarModalidades() {
        try {
            criarArquivo(MODALIDADES_FILE_PATH);
            // Arquivo modalidades.csv segue o padrão ID;NOME;DESCRICAO
            List<String> linhas = Files.readAllLines(MODALIDADES_FILE_PATH, StandardCharsets.UTF_8);
            return linhas.stream()
                .skip(1)
                .map(linha -> {
                    try {
                        String[] dados = linha.split(";");
                        int id = Integer.parseInt(dados[0]);
                        String nome = dados[1];
                        String descricao = dados[2];
                        return Optional.of(new Modalidade(id, nome, descricao));
                    } catch (Exception e) {
                        return Optional.<Modalidade>empty();
                    }
                })
                .filter(Optional::isPresent)
                .map(Optional::get)
                .collect(Collectors.toCollection(ArrayList::new));
        } catch (IOException e) {
            throw new LerArquivoException("Falha ao ler arquivo: %s".formatted(e.getMessage()));
        }
    }

    private ArrayList<Instrutor> carregarInstrutores() {
        try {
            criarArquivo(INSTRUTORES_FILE_PATH);
            // Arquivo instrutores.csv segue o padrão ID;NOME
            List<String> linhas = Files.readAllLines(INSTRUTORES_FILE_PATH, StandardCharsets.UTF_8);
            return linhas.stream()
                .skip(1)
                .map(linha -> {
                    try {
                        String[] dados = linha.split(";");
                        int id = Integer.parseInt(dados[0]);
                        String nome = dados[1];
                        return Optional.of(new Instrutor(nome, id));
                    } catch (Exception e) {
                        return Optional.<Instrutor>empty();
                    }
                })
                .filter(Optional::isPresent)
                .map(Optional::get)
                .collect(Collectors.toCollection(ArrayList::new));
        } catch (IOException e) {
            throw new LerArquivoException("Falha ao ler arquivo: %s".formatted(e.getMessage()));
        }
    }

    private List<Sala> carregarSalas() {
        try {
            criarArquivo(SALAS_FILE_PATH);
            List<String> linhas = Files.readAllLines(SALAS_FILE_PATH, StandardCharsets.UTF_8);
            return linhas.stream()
                .skip(1)
                .map(linha -> {
                    try {
                        // Arquivo aulas.csv segue o padrão ID;NOME
                        String[] dados = linha.split(";");
                        int id = Integer.parseInt(dados[0]);
                        String nome = dados[1];
                        return Optional.of(new Sala(id, nome));
                    } catch (Exception e) {
                        return Optional.<Sala>empty();
                    }
                })
                .filter(Optional::isPresent)
                .map(Optional::get)
                .collect(Collectors.toCollection(ArrayList::new));
        } catch (IOException e) {
            throw new LerArquivoException("Falha ao ler arquivo: %s".formatted(e.getMessage()));
        }
    }

    private ArrayList<Aula> carregarAulas() {
        try {
            criarArquivo(AULAS_FILE_PATH);
            List<String> linhas = Files.readAllLines(AULAS_FILE_PATH, StandardCharsets.UTF_8);
            return linhas.stream()
                .skip(1)
                .map(linha -> {
                    try {
                        // Arquivo aulas.csv segue o padrão ID;HORARIO;DURACAO_HORAS;CAPACIDADE;MODALIDADE_ID;INSTRUTOR_ID;SALA_ID;CONCLUIDO
                        String[] dados = linha.split(";");
                        int id = Integer.parseInt(dados[0]);
                        LocalDateTime horario = LocalDateTime.parse(dados[1]);
                        int duracaoHoras = Integer.parseInt(dados[2]);
                        int capacidade = Integer.parseInt(dados[3]);
                        int modalidadeId = Integer.parseInt(dados[4]);
                        int instrutorId = Integer.parseInt(dados[5]);
                        int salaId = Integer.parseInt(dados[6]);
                        boolean concluido = Boolean.parseBoolean(dados[7]);
                        Modalidade modalidade = buscarModalidade(modalidadeId);
                        Instrutor instrutor = buscarInstrutor(instrutorId);
                        Sala sala = buscarSala(salaId);
                        return Optional.of(new Aula(id, sala, modalidade, instrutor, horario, duracaoHoras, capacidade, concluido));
                    } catch (Exception e) {
                        return Optional.<Aula>empty();
                    }
                })
                .filter(Optional::isPresent)
                .map(Optional::get)
                .collect(Collectors.toCollection(ArrayList::new));
        } catch (IOException e) {
            throw new LerArquivoException("Falha ao ler arquivo: %s".formatted(e.getMessage()));
        }
    }

    private ArrayList<Reserva> carregarReservas() {
        try {
            criarArquivo(RESERVAS_FILE_PATH);
            // Arquivo reservas.csv segue o padrão ID;ALUNO_ID;AULA_ID
            List<String> linhas = Files.readAllLines(RESERVAS_FILE_PATH, StandardCharsets.UTF_8);
            return linhas.stream()
                .skip(1)
                .map(linha -> {
                    try {
                        String[] dados = linha.split(";");
                        int id = Integer.parseInt(dados[0]);
                        int alunoId = Integer.parseInt(dados[1]);
                        int aulaId = Integer.parseInt(dados[2]);
                        boolean presente = Boolean.parseBoolean(dados[3]);
                        Aula aula = buscarAula(aulaId);
                        Aluno aluno = buscarAluno(alunoId);
                        return Optional.of(new Reserva(id, aluno, aula, presente));
                    } catch (Exception e) {
                        return Optional.<Reserva>empty();
                    }
                })
                .filter(Optional::isPresent)
                .map(Optional::get)
                .collect(Collectors.toCollection(ArrayList::new));
        } catch (IOException e) {
            throw new LerArquivoException("Falha ao ler arquivo: %s".formatted(e.getMessage()));
        }
    }

    private void criarArquivo(Path path) throws IOException {
        Files.createDirectories(path.getParent());

        if (Files.notExists(path)) {
            Files.createFile(path);
        }
    }

    /**
     * Retorna true se existe reserva do aluno no mesmo horário.
     */
    public boolean existeReserva(Aluno aluno, Aula aula) {
        return this.reservas.stream().anyMatch(reserva -> reserva.getAluno().equals(aluno) &&
                                                          isAulasColidem(aula, reserva.getAula()));
    }

    /**
     * Retorna true se os horários das aulas colidem.
     */
    private boolean isAulasColidem(Aula aula, Aula aulaSalva) {
        return !(aula.getHorario().equals(aulaSalva.getHorarioFim()) ||
                 aula.getHorario().isAfter(aulaSalva.getHorarioFim()) ||
                 aulaSalva.getHorario().equals(aula.getHorarioFim()) ||
                 aulaSalva.getHorario().isAfter(aula.getHorarioFim()));
    }

    /**
     * Retorna true se as aulas são na mesma sala.
     */
    private boolean isSalasIguais(Aula aula, Aula aulaSalva) {
        return aula.getSala().equals(aulaSalva.getSala());
    }

    /**
     * Retorna true se os instrutores são iguais.
     */
    private boolean isInstrutoresIguais(Aula aula, Aula aulaSalva) {
        return aula.getInstrutor().equals(aulaSalva.getInstrutor());
    }

    public List<Aluno> listarAlunosAtivos() {
        return this.alunos.stream().filter(aluno -> aluno.getContrato().isAtivo())
            .toList();
    }
}
