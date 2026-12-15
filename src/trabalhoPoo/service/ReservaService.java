package trabalhoPoo.service;

import trabalhoPoo.domain.Aluno;
import trabalhoPoo.domain.Aula;
import trabalhoPoo.domain.Reserva;
import trabalhoPoo.exception.LerArquivoException;
import trabalhoPoo.util.ArquivoUtil;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

public class ReservaService {

    private static final Path RESERVAS_FILE_PATH = Path.of("dados/reservas.csv");
    private static final String RESERVAS_HEADER = "ID;ALUNO_ID;AULA_ID;IS_PRESENTE";

    private final List<Reserva> reservas;

    public ReservaService(AulaService aulaService, AlunoService alunoService) {
        this.reservas = carregarReservas(aulaService, alunoService);
    }

    public List<Reserva> listarReservas() {
        return reservas;
    }

    public List<Reserva> listarPorAluno(Aluno aluno) {
        return this.reservas.stream()
            .filter(reserva -> reserva.getAluno().equals(aluno))
            .toList();
    }

    public void cadastrarReserva(Reserva reserva) {
        reservas.add(reserva);
        ArquivoUtil.persistirRecursos(reservas, RESERVAS_HEADER, RESERVAS_FILE_PATH, "Reserva");
    }

    public long contarVagas(Aula aula) {
        return aula.getCapacidade() - this.contarReservas(aula);
    }

    public long contarReservas(Aula aula) {
        return this.reservas.stream().filter(reserva -> reserva.getAula().equals(aula))
            .count();
    }

    public long contarPresentes(Aula aula) {
        return this.reservas.stream()
            .filter(reserva -> reserva.getAula().equals(aula))
            .filter(Reserva::isPresente)
            .count();
    }

    public void atualizarReservas() {
        ArquivoUtil.persistirRecursos(reservas, RESERVAS_HEADER, RESERVAS_FILE_PATH, "Reserva");
    }

    /**
     * Retorna true se existe reserva do aluno no mesmo horário.
     */
    public boolean existeReserva(Aluno aluno, Aula aula) {
        return this.reservas.stream().anyMatch(reserva -> reserva.getAluno().equals(aluno) &&
                                                          AulaService.isAulasColidem(aula, reserva.getAula()));
    }

    private List<Reserva> carregarReservas(AulaService aulaService, AlunoService alunoService) {
        try {
            ArquivoUtil.criarArquivo(RESERVAS_FILE_PATH);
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
                        Aula aula = aulaService.buscarAula(aulaId);
                        Aluno aluno = alunoService.buscarAluno(alunoId);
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

}
