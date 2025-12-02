package escola.repository;

import escola.model.Professor;
import java.util.ArrayList;
import java.util.List;

public class ProfessorRepository {

    private List<Professor> professores = new ArrayList<>();
    private int nextId = 1;

    public void adicionarProfessor(Professor professor) {
        professor.setId(nextId++);
        professores.add(professor);
    }

    public Professor buscarPorId(int id) {
        return professores.stream()
                .filter(p -> p.getId() == id)
                .findFirst()
                .orElse(null);
    }

    public Professor buscarPorLogin(String login) {
        return professores.stream()
                .filter(p -> p.getLogin().equals(login))
                .findFirst()
                .orElse(null);
    }

    public List<Professor> listar() {
        return professores;
    }
}
