package escola.Service;

import escola.model.Aluno;
import escola.model.Avaliacao;

import java.util.Scanner;

public class AvaliacaoService {

    public void atribuirNota(Scanner sc, Aluno aluno) {
        if (aluno == null) {
            System.out.println("Aluno inválido.");
            return;
        }

        System.out.print("Descrição da avaliação: ");
        String desc = sc.nextLine();

        System.out.print("Nota (0-10): ");
        double nota = sc.nextDouble();
        sc.nextLine();

        try {
            Avaliacao a = new Avaliacao(desc);
            a.atribuirNota(nota);
            aluno.adicionarAvaliacao(a);
            System.out.println("Avaliacao adicionada.");
        } catch (IllegalArgumentException e) {
            System.out.println("Erro: " + e.getMessage());
        }
    }

    public void listarNotas(Aluno aluno) {
        if (aluno == null) {
            System.out.println("Aluno inválido.");
            return;
        }
        System.out.println("\nNotas do aluno " + aluno.getNome() + ":");
        if (aluno.getAvaliacoes().isEmpty()) {
            System.out.println("Nenhuma avaliação registrada.");
            return;
        }
        aluno.getAvaliacoes().forEach(System.out::println);
    }

    public void mostrarMedia(Aluno aluno) {
        if (aluno == null) {
            System.out.println("Aluno inválido.");
            return;
        }
        System.out.println("Média do aluno " + aluno.getNome() + ": " + String.format("%.2f", aluno.calcularMedia()));
    }
}
