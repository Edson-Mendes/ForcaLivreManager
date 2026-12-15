package trabalhoPoo.service;

import trabalhoPoo.domain.Modalidade;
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

public class ModalidadeService {

    private static final Path MODALIDADES_FILE_PATH = Path.of("dados/modalidades.csv");
    private static final String MODALIDADES_HEADER = "ID;NOME;DESCRICAO";

    private List<Modalidade> modalidades;

    public ModalidadeService() {
        this.modalidades = this.carregarModalidades();
    }

    public List<Modalidade> listarModalidades() {
        return modalidades;
    }

    public void cadastrarModalidade(Modalidade modalidade) {
        modalidades.add(modalidade);
        ArquivoUtil.persistirRecursos(modalidades, MODALIDADES_HEADER, MODALIDADES_FILE_PATH, "Modalidade");
    }

    public Modalidade buscarModalidade(int id) {
        for (Modalidade modalidade : modalidades) {
            if (modalidade.getId() == id) {
                return modalidade;
            }
        }
        return null;
    }

    private List<Modalidade> carregarModalidades() {
        try {
            ArquivoUtil.criarArquivo(MODALIDADES_FILE_PATH);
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
}
