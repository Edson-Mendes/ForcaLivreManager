package trabalhoPoo.service;

import trabalhoPoo.domain.Instrutor;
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

public class InstrutorService {

    private static final Path INSTRUTORES_FILE_PATH = Path.of("dados/instrutores.csv");
    private static final String INSTRUTORES_HEADER = "ID;NOME";

    private final List<Instrutor> instrutores;

    public InstrutorService() {
        this.instrutores = carregarInstrutores();
    }

    public List<Instrutor> listarInstrutores() {
        return this.instrutores;
    }

    public void cadastrarInstrutor(Instrutor instrutor) {
        instrutores.add(instrutor);
        ArquivoUtil.persistirRecursos(instrutores, INSTRUTORES_HEADER, INSTRUTORES_FILE_PATH, "Instrutor");
    }

    public Instrutor buscarInstrutor(int id) {
        for (Instrutor instrutor : instrutores) {
            if (instrutor.getId() == id) {
                return instrutor;
            }
        }
        return null;
    }

    private List<Instrutor> carregarInstrutores() {
        try {
            ArquivoUtil.criarArquivo(INSTRUTORES_FILE_PATH);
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

}
