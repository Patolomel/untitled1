package escola.repository;

import escola.model.Admin;
import java.util.ArrayList;
import java.util.List;

public class AdminRepository {

    private List<Admin> admins = new ArrayList<>();
    private int nextId = 1;

    public void adicionarAdmin(Admin admin) {
        admin.setId(nextId++);
        admins.add(admin);
    }

    public Admin buscarPorId(int id) {
        return admins.stream()
                .filter(a -> a.getId() == id)
                .findFirst()
                .orElse(null);
    }

    public Admin buscarPorLogin(String login) {
        return admins.stream()
                .filter(a -> a.getLogin().equals(login))
                .findFirst()
                .orElse(null);
    }

    public List<Admin> listar() {
        return admins;
    }
}
