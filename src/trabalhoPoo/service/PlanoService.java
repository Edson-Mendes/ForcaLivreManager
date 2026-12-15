package trabalhoPoo.service;

import trabalhoPoo.domain.Plano;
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

public class PlanoService {

    private static final Path PLANOS_FILE_PATH = Path.of("dados/planos.csv");
    private static final String PLANOS_HEADER = "ID;NOME;DURACAO";

    private final List<Plano> planos;

    public PlanoService() {
        this.planos = carregarPlanos();
    }

    public List<Plano> listarPlanos() {
        return planos;
    }

    public void cadastrarPlano(Plano plano) {
        planos.add(plano);
        ArquivoUtil.persistirRecursos(planos, PLANOS_HEADER, PLANOS_FILE_PATH, "Plano");
    }

    public Plano buscarPlano(int id) {
        for (Plano plano : planos) {
            if (plano.getId() == id) {
                return plano;
            }
        }
        return null;
    }

    private List<Plano> carregarPlanos() {
        try {
            ArquivoUtil.criarArquivo(PLANOS_FILE_PATH);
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
}
