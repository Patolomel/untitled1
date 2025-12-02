package escola.repository;

import escola.model.Aluno;
import java.util.ArrayList;
import java.util.List;

public class AlunoRepository {

    private List<Aluno> alunos = new ArrayList<>();
    private int nextId = 1;

    public void adicionarAluno(Aluno aluno) {
        aluno.setId(nextId++);
        alunos.add(aluno);
    }

    public Aluno buscarAluno(int id) {
        return alunos.stream()
                .filter(a -> a.getId() == id)
                .findFirst()
                .orElse(null);
    }

    public Aluno buscarPorLogin(String login) {
        return alunos.stream()
                .filter(a -> a.getLogin().equals(login))
                .findFirst()
                .orElse(null);
    }

    public List<Aluno> listarAlunos() {
        return alunos;
    }
}
