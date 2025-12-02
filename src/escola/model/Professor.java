package escola.model;

public class Professor extends Usuario implements Relatorio {

    @Override
    public void gerarRelatorio() {
        System.out.println("RELATÓRIO DE PROFESSOR:");
        System.out.println("Nome: " + getNome());
        System.out.println("Especialidade: " + especialidade);
        System.out.println("ID: " + getId());
        System.out.println("-------------------------");

    }

    private String especialidade;

    public Professor(String nome, String login, String senha, String especialidade) {
        super(nome, login, senha);
        this.especialidade = especialidade;
    }

    public String getEspecialidade() { return especialidade; }

    @Override
    public boolean autenticar(String login, String senha) {
        return this.login.equals(login) && this.senha.equals(senha);
    }
}
