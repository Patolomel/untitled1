package escola.Service;

import escola.model.*;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class TurmaService {

    private List<Turma> turmas = new ArrayList<>();
    private int nextId = 1;

    private AlunoService alunoService;

    public TurmaService(AlunoService alunoService) {
        this.alunoService = alunoService;
    }

    public void criarTurma(Scanner sc, ProfessorService professorService) {

        System.out.println("\n=== Criar Turma ===");
        System.out.print("Nome do curso: ");
        String nomeCurso = sc.nextLine();

        // --- CORREÇÃO: Perguntar Carga Horária ---
        System.out.print("Carga Horária: ");
        int carga = sc.nextInt();
        sc.nextLine(); // Consumir quebra de linha
        // -----------------------------------------

        System.out.println("Tipo do curso:");
        System.out.println("1 - Presencial");
        System.out.println("2 - EAD");
        int tipo = sc.nextInt();
        sc.nextLine();

        Curso curso;

        if (tipo == 1) {
            System.out.print("Sala de aula: ");
            String sala = sc.nextLine();
            // Passamos a carga horária para o construtor atualizado
            curso = new CursoPresencial(nomeCurso, carga, sala);
        } else {
            System.out.print("Plataforma virtual: ");
            String plataforma = sc.nextLine();
            // Passamos a carga horária para o construtor atualizado
            curso = new CursoEAD(nomeCurso, carga, plataforma);
        }

        System.out.print("ID do professor: ");
        int idProf = sc.nextInt();
        sc.nextLine();

        Professor professor = professorService.buscarProfessor(idProf);

        if (professor == null) {
            System.out.println("Professor não encontrado!");
            return;
        }

        Turma turma = new Turma(nextId++, curso, professor);
        turmas.add(turma);

        System.out.println("Turma criada com sucesso! ID: " + turma.getId());
    }

    public Turma buscarTurma(int id) {
        return turmas.stream()
                .filter(t -> t.getId() == id)
                .findFirst()
                .orElse(null);
    }

    public void matricularAluno(int idTurma, int idAluno) {
        Turma turma = buscarTurma(idTurma);
        Aluno aluno = alunoService.buscarAluno(idAluno);

        if (turma == null || aluno == null) {
            System.out.println("Turma ou aluno não encontrado!");
            return;
        }

        turma.adicionarAluno(aluno);
        System.out.println("Aluno matriculado com sucesso!");
    }

    public void listarTurmas() {
        turmas.forEach(System.out::println);
    }
}