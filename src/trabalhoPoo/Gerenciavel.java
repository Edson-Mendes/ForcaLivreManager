	package trabalhoPoo;
import trabalhoPoo.domain.*;

import java.util.List;

public interface Gerenciavel {
    void cadAluno(Aluno aluno);
    void cadPlano(Plano plano);
    void cadModalidade(Modalidade modalidade);
    void cadInstrutor(Instrutor instrutor);
    void cadAula(Aula aula);
    void cadReserva(Reserva reserva);
    List<Aluno> listarAlunos();
    List<Plano> listarPlanos();
    List<Modalidade> listarModalidades();
    List<Instrutor> listarInstrutores();
    List<Aula> listarAulas();
}
