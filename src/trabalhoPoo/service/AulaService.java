package trabalhoPoo.service;

import trabalhoPoo.domain.*;
import trabalhoPoo.exception.LerArquivoException;
import trabalhoPoo.util.ArquivoUtil;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

public class AulaService {

    private static final Path AULAS_FILE_PATH = Path.of("dados/aulas.csv");
    private static final String AULAS_HEADER = "ID;HORARIO;DURACAO_HORAS;CAPACIDADE;MODALIDADE_ID;INSTRUTOR_ID;SALA_ID;CONCLUIDO";

    private final List<Aula> aulas;

    public AulaService(ModalidadeService modalidadeService, InstrutorService instrutorService, SalaService salaService) {
        this.aulas = carregarAulas(modalidadeService, instrutorService, salaService);
    }

    public List<Aula> listarAulas() {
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

    public List<Aula> listarPorModalidade(Modalidade modalidade) {
        return this.aulas.stream()
            .filter(aula -> aula.getModalidade().equals(modalidade))
            .toList();
    }

    public List<Aula> listarAulasConcluidas() {
        return this.aulas.stream()
            .filter(Aula::isConcluido)
            .toList();
    }

    public List<Aula> listarProximasAulas() {
        return this.aulas.stream()
            .filter(aula -> aula.getHorario().isAfter(LocalDateTime.now()))
            .sorted(Comparator.comparing(Aula::getHorario))
            .toList();
    }

    public void cadastrarAula(Aula aula) {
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
        ArquivoUtil.persistirRecursos(aulas, AULAS_HEADER, AULAS_FILE_PATH, "Aula");
    }

    public Aula buscarAula(int id) {
        for (Aula aula : aulas) {
            if (aula.getId() == id) {
                return aula;
            }
        }
        return null;
    }

    public void atualizarAulas() {
        ArquivoUtil.persistirRecursos(aulas, AULAS_HEADER, AULAS_FILE_PATH, "Aula");
    }

    /**
     * Retorna true se os horários das aulas colidem.
     */
    public static boolean isAulasColidem(Aula aula, Aula aulaSalva) {
        return !(aula.getHorario().equals(aulaSalva.getHorarioFim()) ||
                 aula.getHorario().isAfter(aulaSalva.getHorarioFim()) ||
                 aulaSalva.getHorario().equals(aula.getHorarioFim()) ||
                 aulaSalva.getHorario().isAfter(aula.getHorarioFim()));
    }

    private List<Aula> carregarAulas(ModalidadeService modalidadeService, InstrutorService instrutorService, SalaService salaService) {
        try {
            ArquivoUtil.criarArquivo(AULAS_FILE_PATH);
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
                        Modalidade modalidade = modalidadeService.buscarModalidade(modalidadeId);
                        Instrutor instrutor = instrutorService.buscarInstrutor(instrutorId);
                        Sala sala = salaService.buscarSala(salaId);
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

}
