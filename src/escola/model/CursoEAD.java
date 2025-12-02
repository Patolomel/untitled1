package escola.model;

public class CursoEAD extends Curso {

    private String plataforma;

    public CursoEAD(String nome, int cargaHoraria, String plataforma) {
        super(null, nome, cargaHoraria);
        this.plataforma = plataforma;
    }

    public String getPlataforma() {
        return plataforma;
    }

    @Override
    public String detalharCurso() {
        return "Curso EAD: " + nome +
                " (" + cargaHoraria + "h) | Plataforma: " + plataforma +
                " | ID: " + (id != null ? id : "Gerando...");
    }
}