package trabalhoPoo.service;

import trabalhoPoo.domain.Sala;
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

public class SalaService {

    private static final Path SALAS_FILE_PATH = Path.of("dados/salas.csv");
    private static final String SALAS_HEADER = "ID;NOME";

    private final List<Sala> salas;

    public SalaService() {
        this.salas = carregarSalas();
    }

    public List<Sala> listarSalas() {
        return this.salas;
    }

    public void cadastrarSala(Sala sala) {
        salas.add(sala);
        ArquivoUtil.persistirRecursos(salas, SALAS_HEADER, SALAS_FILE_PATH, "Sala");
    }

    public Sala buscarSala(int id) {
        for (Sala sala : this.salas) {
            if (sala.getId() == id)
                return sala;
        }
        return null;
    }

    private List<Sala> carregarSalas() {
        try {
            ArquivoUtil.criarArquivo(SALAS_FILE_PATH);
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

}
