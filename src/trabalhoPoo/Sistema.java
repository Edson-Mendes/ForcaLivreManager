
package trabalhoPoo;

import java.util.ArrayList;

public class Sistema implements Gerenciavel {

    private ArrayList<Aluno> alunos = new ArrayList<>();
    private ArrayList<Plano> planos = new ArrayList<>();
    private ArrayList<Modalidade> modalidades = new ArrayList<>();
    private ArrayList<Instrutor> instrutores = new ArrayList<>();
    private ArrayList<Aula> aulas = new ArrayList<>();
    private ArrayList<Reserva> reservas = new ArrayList<>();

    @Override
    public void cadAluno(Aluno aluno) {
        alunos.add(aluno);
    }

    @Override
    public void cadPlano(Plano plano) {
        planos.add(plano);
    }

    @Override
    public void cadModalidade(Modalidade modalidade) {
        modalidades.add(modalidade);
    }

    @Override
    public void cadInstrutor(Instrutor instrutor) {
        instrutores.add(instrutor);
    }

    @Override
    public void cadAula(Aula aula) {
        aulas.add(aula);
    }

    @Override
    public ArrayList<Aluno> listarAlunos() {
        return alunos;
    }

    @Override
    public ArrayList<Plano> listarPlanos() {
        return planos;
    }

    @Override
    public ArrayList<Modalidade> listarModalidades() {
        return modalidades;
    }

    @Override
    public ArrayList<Instrutor> listarInstrutores() {
        return instrutores;
    }

    @Override
    public ArrayList<Aula> listarAulas() {
        return aulas;
    }

    public ArrayList<Reserva> listarReservas() {
        return reservas;
    }

    public Plano buscarPlano(int id) {
        for (Plano plano : planos) {
            if (plano.getId() == id) {
                return plano;
            }
        }
        return null;
    }

    public Modalidade buscarModalidade(int id) {
        for (Modalidade modalidade : modalidades) {
            if (modalidade.getId() == id) {
                return modalidade;
            }
        }
        return null;
    }

    public Instrutor buscarInstrutor(int id) {
        for (Instrutor instrutor : instrutores) {
            if (instrutor.getID() == id) {
                return instrutor;
            }
        }
        return null;
    }
}
