package escola.Service;

import escola.model.Professor;
import escola.repository.ProfessorRepository;

public class ProfessorService {

    private ProfessorRepository repository;

    public ProfessorService(ProfessorRepository repository) {
        this.repository = repository;
    }

    public Professor cadastrarProfessor(String nome, String login, String senha, String especialidade) {

        Professor professor = new Professor(nome, login, senha, especialidade);

        repository.adicionarProfessor(professor);

        System.out.println("Professor cadastrado com sucesso! ID: " + professor.getId());

        return professor;
    }

    public Professor buscarProfessor(int id) {
        return repository.buscarPorId(id);
    }

    public void listarProfessores() {
        repository.listar().forEach(System.out::println);
    }
}
