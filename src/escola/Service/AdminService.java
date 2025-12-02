package escola.Service;

import escola.model.Admin;
import escola.repository.AdminRepository;

public class AdminService {

    private AdminRepository repo = new AdminRepository();

    public Admin cadastrarAdmin(String nome, String login, String senha) {
        Admin admin = new Admin(nome, login, senha);
        repo.adicionarAdmin(admin);
        System.out.println("Admin cadastrado! ID: " + admin.getId());
        return admin;
    }

    public Admin buscarAdmin(int id) {
        return repo.buscarPorId(id);
    }

    public void listarAdmins() {
        repo.listar().forEach(System.out::println);
    }
}
