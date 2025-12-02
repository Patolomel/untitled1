package escola.Service;

import escola.model.Curso;
import escola.model.CursoEAD;
import escola.model.CursoPresencial;
import escola.repository.CursoRepository;

import java.util.Scanner;

public class CursoService {

    private CursoRepository repository;

    public CursoService(CursoRepository repository) {
        this.repository = repository;
    }

    public void criarCurso(Scanner sc) {

        System.out.println("\n=== Criar Curso ===");
        System.out.println("1 - Curso EAD");
        System.out.println("2 - Curso Presencial");
        System.out.print("Escolha o tipo: ");
        int tipo = sc.nextInt();
        sc.nextLine();

        System.out.print("Nome do curso: ");
        String nomeCurso = sc.nextLine();

        System.out.print("Carga Horária (horas): ");
        int carga = sc.nextInt();
        sc.nextLine();

        Curso curso;

        if (tipo == 1) {
            System.out.print("Plataforma: ");
            String plataforma = sc.nextLine();
            curso = new CursoEAD(nomeCurso, carga, plataforma);

        } else if (tipo == 2) {
            System.out.print("Sala: ");
            String sala = sc.nextLine();
            curso = new CursoPresencial(nomeCurso, carga, sala);

        } else {
            System.out.println("Tipo inválido!");
            return;
        }

        repository.adicionarCurso(curso);

        System.out.println("Curso cadastrado com sucesso! ID: " + curso.getId());
        System.out.println(curso);
    }

    public Curso buscarCurso(String id) {
        return repository.buscarPorId(id);
    }

    public void listarCursos() {
        System.out.println("\n=== Lista de Cursos ===");
        repository.listar().forEach(System.out::println);
    }
}