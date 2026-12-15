package trabalhoPoo.service;

import trabalhoPoo.domain.Aluno;
import trabalhoPoo.domain.Plano;
import trabalhoPoo.exception.LerArquivoException;
import trabalhoPoo.util.ArquivoUtil;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

public class AlunoService {

    private static final Path ALUNOS_FILE_PATH = Path.of("dados/alunos.csv");
    private static final String ALUNOS_HEADER = "ID;NOME;PLANO_ID;INICIO_PLANO";

    private final List<Aluno> alunos;

    public AlunoService(PlanoService planoService) {
        this.alunos = carregarAlunos(planoService);
    }

    public List<Aluno> listarAlunos() {
        return this.alunos;
    }

    public List<Aluno> listarAlunosVencidos() {
        return this.alunos.stream().filter(aluno -> !aluno.getContrato().isAtivo()).toList();
    }

    public List<Aluno> listarAlunosAtivos() {
        return this.alunos.stream().filter(aluno -> aluno.getContrato().isAtivo())
            .toList();
    }

    public void cadastrarAluno(Aluno aluno) {
        alunos.add(aluno);
        ArquivoUtil.persistirRecursos(alunos, ALUNOS_HEADER, ALUNOS_FILE_PATH, "Aluno");
    }

    public Aluno buscarAluno(int id) {
        for (Aluno aluno : alunos) {
            if (aluno.getId() == id) {
                return aluno;
            }
        }
        return null;
    }

    public void atualizarPlano(Aluno aluno, Plano plano) {
        aluno.atualizarPlano(plano);
        ArquivoUtil.persistirRecursos(alunos, ALUNOS_HEADER, ALUNOS_FILE_PATH, "Aluno");
    }

    private List<Aluno> carregarAlunos(PlanoService planoService) {
        try {
            ArquivoUtil.criarArquivo(ALUNOS_FILE_PATH);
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
                        Plano plano = planoService.buscarPlano(planoId);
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

}
