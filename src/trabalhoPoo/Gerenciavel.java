	package trabalhoPoo;
import java.util.List;

public interface Gerenciavel {
    void cadAluno(Aluno aluno);
    void cadPlano(Plano plano);
    void cadModalidade(Modalidade modalidade);
    void cadInstrutor(Instrutor instrutor);
    void cadAula(Aula aula);
    List<Aluno> listarAlunos();
    List<Plano> listarPlanos();
    List<Modalidade> listarModalidades();
    List<Instrutor> listarInstrutores();
    List<Aula> listarAulas();
}
