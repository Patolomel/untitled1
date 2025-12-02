package escola.Service;

import escola.model.Aluno;
import escola.model.Admin;
import escola.model.Professor;
import escola.repository.AlunoRepository;
import escola.repository.ProfessorRepository;
import escola.repository.AdminRepository;

public class AuthService {

    private AlunoRepository alunoRepo;
    private ProfessorRepository professorRepo;
    private AdminRepository adminRepo;

    public AuthService(AlunoRepository alunoRepo, ProfessorRepository professorRepo, AdminRepository adminRepo) {
        this.alunoRepo = alunoRepo;
        this.professorRepo = professorRepo;
        this.adminRepo = adminRepo;
    }

    public void autenticar(String login, String senha) {


        Aluno aluno = alunoRepo.buscarPorLogin(login);
        if (aluno != null && aluno.autenticar(login, senha)) {
            System.out.println("Aluno autenticado! Bem-vindo, " + aluno.getNome());
            return;
        }


        Professor professor = professorRepo.buscarPorLogin(login);
        if (professor != null && professor.autenticar(login, senha)) {
            System.out.println("Professor autenticado! Bem-vindo, " + professor.getNome());
            return;
        }


        Admin admin = adminRepo.buscarPorLogin(login);
        if (admin != null && admin.autenticar(login, senha)) {
            System.out.println("ADMIN autenticado! Bem-vindo, " + admin.getNome());
            return;
        }

        System.out.println("❌ Login ou senha incorretos!");
    }
}