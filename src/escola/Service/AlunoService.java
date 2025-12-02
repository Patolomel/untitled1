package escola.Service;

import escola.model.Aluno;
import escola.repository.AlunoRepository;

public class AlunoService {

    private AlunoRepository repository = new AlunoRepository();

    public Aluno cadastrarAluno(String nome, String login, String senha) {
        Aluno aluno = new Aluno(nome, login, senha);
        repository.adicionarAluno(aluno);
        System.out.println("Aluno cadastrado! ID: " + aluno.getId());
        return aluno;
    }

    public Aluno buscarAluno(int id) {
        return repository.buscarAluno(id);
    }

    public void listarAlunos() {
        repository.listarAlunos().forEach(System.out::println);
    }
}
