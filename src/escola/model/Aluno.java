package escola.model;

import java.util.ArrayList;
import java.util.List;

public class Aluno extends Usuario implements Relatorio {

    @Override
    public void gerarRelatorio() {
        System.out.println("RELATÓRIO DE ALUNO:");
        System.out.println("Nome: " + getNome());
        System.out.println("Curso: " + (getCurso() != null ? getCurso().getNome() : "Não matriculado"));
        System.out.println("Média Atual: " + String.format("%.2f", calcularMedia()));

        System.out.println("Histórico de Notas:");
        if (getAvaliacoes().isEmpty()) {
            System.out.println("- Sem avaliações.");
        } else {
            for (Avaliacao av : getAvaliacoes()) {
                System.out.println("- " + av.getDescricao() + ": " + av.getNota());
            }
        }
        System.out.println("-------------------------");
    }

    private Curso curso;

    private List<Avaliacao> avaliacoes = new ArrayList<>(); // ⬅ NECESSÁRIO PARA AVALIAÇÃO

    public Aluno(String nome, String login, String senha) {
        super(nome, login, senha);
    }

    public Curso getCurso() { return curso; }

    public void setCurso(Curso curso) { this.curso = curso; }

    public void adicionarAvaliacao(Avaliacao avaliacao) {
        avaliacoes.add(avaliacao);
    }

    public List<Avaliacao> getAvaliacoes() {
        return avaliacoes;
    }

    public double calcularMedia() {
        if (avaliacoes.isEmpty()) return 0;

        double soma = 0;
        for (Avaliacao av : avaliacoes) {
            soma += av.getNota();
        }
        return soma / avaliacoes.size();
    }

    @Override
    public boolean autenticar(String login, String senha) {
        return this.login.equals(login) && this.senha.equals(senha);
    }

    @Override
    public String toString() {
        return "Aluno ID: " + id +
                " | Nome: " + nome +
                " | Login: " + login +
                " | Curso: " + (curso != null ? curso.getNome() : "Nenhum") +
                " | Média: " + String.format("%.2f", calcularMedia());
    }
}
