package escola.model;

import java.util.ArrayList;
import java.util.List;

public class Turma {

    private int id;
    private Curso curso;
    private Professor professor;
    private List<Aluno> alunos = new ArrayList<>();

    public Turma(int id, Curso curso, Professor professor) {
        this.id = id;
        this.curso = curso;
        this.professor = professor;
    }

    public int getId() { return id; }

    public Curso getCurso() { return curso; }

    public Professor getProfessor() { return professor; }

    public List<Aluno> getAlunos() { return alunos; }

    public void adicionarAluno(Aluno aluno) {
        aluno.setCurso(curso);
        alunos.add(aluno);
    }

    public void removerAluno(Aluno aluno) {
        alunos.remove(aluno);
    }

    @Override
    public String toString() {
        return "Turma ID: " + id +
                " | Curso: " + curso.detalharCurso() +
                " | Professor: " + professor.getNome() +
                " | Alunos: " + alunos.size();
    }
}
