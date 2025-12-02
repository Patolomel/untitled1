package escola;

import escola.Service.*;
import escola.repository.*;
import escola.model.Aluno; // Importação necessária para manipular Aluno nos casos de notas
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        // ---------- REPOSITÓRIOS ----------
        AlunoRepository alunoRepository = new AlunoRepository();
        ProfessorRepository professorRepository = new ProfessorRepository();
        CursoRepository cursoRepository = new CursoRepository();
        AdminRepository adminRepository = new AdminRepository();

        // ---------- SERVICES ----------
        AlunoService alunoService = new AlunoService();
        ProfessorService professorService = new ProfessorService(professorRepository);
        CursoService cursoService = new CursoService(cursoRepository);
        AdminService adminService = new AdminService();

        // TurmaService depende de AlunoService
        TurmaService turmaService = new TurmaService(alunoService);

        // AuthService com todas as dependências
        AuthService authService = new AuthService(alunoRepository, professorRepository, adminRepository);

        // --- NOVOS SERVICES (Fases 3 e 6) ---
        AvaliacaoService avaliacaoService = new AvaliacaoService();
        RelatorioService relatorioService = new RelatorioService();

        // --- CRIAR ADMIN PADRÃO PARA TESTES ---
        // Permite login imediato com User: "admin" e Pass: "123"
        adminRepository.adicionarAdmin(new escola.model.Admin("Administrador", "admin", "123"));

        int opcao;

        do {
            System.out.println("\n===== MENU PRINCIPAL =====");
            System.out.println("1 - Cadastrar Aluno");
            System.out.println("2 - Cadastrar Professor");
            System.out.println("3 - Criar Curso");
            System.out.println("4 - Criar Turma");
            System.out.println("5 - Listar Alunos");
            System.out.println("6 - Listar Professores");
            System.out.println("7 - Listar Cursos");
            System.out.println("8 - Listar Turmas");
            System.out.println("9 - Matricular aluno em turma");
            System.out.println("10 - Autenticar usuário");
            System.out.println("-------------------------");
            System.out.println("11 - Atribuir Nota a Aluno");
            System.out.println("12 - Listar Notas de Aluno");
            System.out.println("13 - Ver Média de Aluno");
            System.out.println("14 - Gerar Relatórios Gerais");
            System.out.println("0 - Sair");
            System.out.print("Escolha: ");

            opcao = sc.nextInt();
            sc.nextLine(); // consumir quebra de linha

            switch (opcao) {

                case 1:
                    System.out.println("\n=== Cadastro de Aluno ===");
                    System.out.print("Nome: ");
                    String nomeAluno = sc.nextLine();
                    System.out.print("Login: ");
                    String loginAluno = sc.nextLine();
                    System.out.print("Senha: ");
                    String senhaAluno = sc.nextLine();

                    alunoService.cadastrarAluno(nomeAluno, loginAluno, senhaAluno);
                    break;

                case 2:
                    System.out.println("\n=== Cadastro de Professor ===");
                    System.out.print("Nome: ");
                    String nomeProf = sc.nextLine();
                    System.out.print("Login: ");
                    String loginProf = sc.nextLine();
                    System.out.print("Senha: ");
                    String senhaProf = sc.nextLine();
                    System.out.print("Especialidade: ");
                    String esp = sc.nextLine();

                    professorService.cadastrarProfessor(nomeProf, loginProf, senhaProf, esp);
                    break;

                case 3:
                    // Chama o serviço que agora pede a Carga Horária
                    cursoService.criarCurso(sc);
                    break;

                case 4:
                    // Chama o serviço que agora pede a Carga Horária para instanciar o curso na turma
                    turmaService.criarTurma(sc, professorService);
                    break;

                case 5:
                    alunoService.listarAlunos();
                    break;

                case 6:
                    professorService.listarProfessores();
                    break;

                case 7:
                    cursoService.listarCursos();
                    break;

                case 8:
                    turmaService.listarTurmas();
                    break;

                case 9:
                    System.out.println("\n=== Matricular Aluno ===");
                    System.out.print("ID da turma: ");
                    int idT = sc.nextInt();
                    System.out.print("ID do aluno: ");
                    int idA = sc.nextInt();
                    turmaService.matricularAluno(idT, idA);
                    break;

                case 10:
                    System.out.println("\n=== Autenticação ===");
                    System.out.print("Login: ");
                    String lg = sc.nextLine();
                    System.out.print("Senha: ");
                    String sn = sc.nextLine();
                    authService.autenticar(lg, sn);
                    break;

                case 11: // Atribuir Nota
                    System.out.println("\n=== Atribuir Nota ===");
                    System.out.print("ID do Aluno: ");
                    int idNota = sc.nextInt();
                    sc.nextLine();

                    Aluno alunoNota = alunoService.buscarAluno(idNota);
                    if (alunoNota != null) {
                        avaliacaoService.atribuirNota(sc, alunoNota);
                    } else {
                        System.out.println("Aluno não encontrado!");
                    }
                    break;

                case 12: // Listar Notas
                    System.out.println("\n=== Notas do Aluno ===");
                    System.out.print("ID do Aluno: ");
                    int idLista = sc.nextInt();
                    sc.nextLine();

                    Aluno alunoLista = alunoService.buscarAluno(idLista);
                    if (alunoLista != null) {
                        avaliacaoService.listarNotas(alunoLista);
                    } else {
                        System.out.println("Aluno não encontrado!");
                    }
                    break;

                case 13: // Ver Média
                    System.out.println("\n=== Média do Aluno ===");
                    System.out.print("ID do Aluno: ");
                    int idMedia = sc.nextInt();
                    sc.nextLine();

                    Aluno alunoMedia = alunoService.buscarAluno(idMedia);
                    if (alunoMedia != null) {
                        avaliacaoService.mostrarMedia(alunoMedia);
                    } else {
                        System.out.println("Aluno não encontrado!");
                    }
                    break;

                case 14: // Relatórios Gerais (Polimorfismo)
                    System.out.println("\n=== RELATÓRIOS GERAIS ===");

                    System.out.println("\n>> [ALUNOS]");
                    relatorioService.imprimirRelatorios(alunoRepository.listarAlunos());

                    System.out.println("\n>> [PROFESSORES]");
                    relatorioService.imprimirRelatorios(professorRepository.listar());

                    System.out.println("\n>> [CURSOS]");
                    relatorioService.imprimirRelatorios(cursoRepository.listar());

                    // Se quiseres listar admins também, basta adicionar:
                    // System.out.println("\n>> [ADMINISTRADORES]");
                    // relatorioService.imprimirRelatorios(adminRepository.listar());
                    break;

                case 0:
                    System.out.println("Encerrando o sistema...");
                    break;

                default:
                    System.out.println("Opção inválida!");
            }

        } while (opcao != 0);

        sc.close();
    }
}