package escola.model;

public abstract class Usuario {

    protected int id;
    protected String nome;
    protected String login;
    protected String senha;

    public Usuario(String nome, String login, String senha) {
        this.nome = nome;
        this.login = login;
        this.senha = senha;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) { this.id = id; }

    public String getNome() { return nome; }

    public String getLogin() { return login; }

    public abstract boolean autenticar(String login, String senha);
}
