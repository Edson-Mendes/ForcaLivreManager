package trabalhoPoo.util;

import trabalhoPoo.exception.CriarRecursoException;

import java.time.LocalDateTime;

/**
 * Utilitário para validar campos comuns entre classes.
 */
public abstract class ValidadorUtil {

    /**
     * Valida id que não pode ser menor ou igual a zero.
     */
    public static void validarId(int id) {
        if (id <= 0)
            throw new CriarRecursoException("id não deve ser menor ou igual a zero.");
    }

    /**
     * Valida que nome não deve ser nulo ou em branco.
     */
    public static void validarNome(String nome) {
        if (nome == null || nome.isBlank())
            throw new CriarRecursoException("nome não deve ser nulo ou em branco.");
    }

    /**
     * Valida duracao que não deve ser menor ou igual a zero.
     */
    public static void validarDuracao(int duracao) {
        if (duracao <= 0)
            throw new CriarRecursoException("duracao não deve ser menor ou igual a zero.");
    }

    /**
     * Valida descricao que não deve ser nulo ou em branco.
     */
    public static void validarDescricao(String descricao) {
        if (descricao == null || descricao.isBlank())
            throw new CriarRecursoException("descricao não deve ser nulo ou em branco.");
    }

    /**
     * Valida capacidade que nao deve ser menor ou igual a zero.
     */
    public static void validarCapacidade(int capacidade) {
        if (capacidade <= 0)
            throw new CriarRecursoException("capacidade não deve ser menor ou igual a zero.");
    }

    /**
     * Valida horário que não deve ser inferior ao horário atual.
     */
    public static void validarHorario(LocalDateTime horario) {
        if (horario == null)
            throw new CriarRecursoException("horario não deve ser null");
        if (LocalDateTime.now().isAfter(horario))
            throw new CriarRecursoException("Horario não deve ser anterior ao horario atual.");
    }

    /**
     * Valida que o objeto não deve ser null.
     * Adaptado para validar qualquer objeto, o tipo é informado apenas para mensagem de erro.
     */
    public static void validarNotNull(Object object, String tipo) {
        if (object == null)
            throw new CriarRecursoException("%s não deve ser null.".formatted(tipo));
    }
}
