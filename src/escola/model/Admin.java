package escola.model;

public class Admin extends Usuario implements Relatorio {

    public Admin(String nome, String login, String senha) {
        super(nome, login, senha);
    }


    @Override
    public boolean autenticar(String login, String senha) {

        return this.login.equals(login) && this.senha.equals(senha);
    }


    @Override
    public void gerarRelatorio() {
        System.out.println("RELATÓRIO DE ADMINISTRADOR:");
        System.out.println("ID: " + getId());
        System.out.println("Nome: " + getNome());
        System.out.println("Login: " + getLogin());
        System.out.println("-------------------------");
    }

    @Override
    public String toString() {
        return "Admin { ID=" + getId() + ", Nome='" + getNome() + "' }";
    }
}