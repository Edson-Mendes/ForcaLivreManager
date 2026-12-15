package trabalhoPoo.util;

import trabalhoPoo.domain.CSV;
import trabalhoPoo.exception.EscreverArquivoException;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;
import java.util.stream.Stream;

public class ArquivoUtil {

    public static void criarArquivo(Path path) throws IOException {
        Files.createDirectories(path.getParent());

        if (Files.notExists(path)) {
            Files.createFile(path);
        }
    }

    public static <T extends CSV> void persistirRecursos(List<T> recursos, String headers, Path recursoFilePath, String recursoName) {
        List<String> linhas = Stream
            .concat(Stream.of(headers), recursos.stream().map(CSV::toCsv))
            .toList();
        try {
            Files.write(recursoFilePath, linhas, StandardCharsets.UTF_8);
            System.out.printf("%s cadastrado com sucesso!%n", recursoName);
        } catch (IOException e) {
            throw new EscreverArquivoException("Não foi possível salvar %s".formatted(recursoName));
        }
    }

}
