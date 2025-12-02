package escola.repository;

import escola.model.Turma;

import java.util.ArrayList;
import java.util.List;

public class TurmaRepository {

    private List<Turma> turmas = new ArrayList<>();
    private int nextId = 1;

    public int gerarId() { return nextId++; }

    public void salvar(Turma t) { turmas.add(t); }

    public List<Turma> listar() { return turmas; }

    public Turma buscarPorId(int id) {
        return turmas.stream().filter(t -> t.getId() == id).findFirst().orElse(null);
    }

    public void remover(int id) { turmas.removeIf(t -> t.getId() == id); }
}
