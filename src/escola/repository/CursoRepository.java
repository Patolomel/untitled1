package escola.repository;

import escola.model.Curso;

import java.util.ArrayList;
import java.util.List;

public class CursoRepository {

    private List<Curso> cursos = new ArrayList<>();
    private int geradorId = 1;

    private String gerarId() {
        return String.valueOf(geradorId++);
    }


    public void adicionarCurso(Curso curso) {
        if (curso.getId() == null) {
            try {
                var campoId = curso.getClass().getSuperclass().getDeclaredField("id");
                campoId.setAccessible(true);
                campoId.set(curso, gerarId());
            } catch (Exception e) {
                throw new RuntimeException("Erro ao definir ID do curso", e);
            }
        }

        cursos.add(curso);
    }


    public Curso buscarPorId(String id) {
        return cursos.stream()
                .filter(c -> c.getId().equals(id))
                .findFirst()
                .orElse(null);
    }


    public List<Curso> listar() {
        return cursos;
    }
}
