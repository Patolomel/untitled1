package escola.model;

public class CursoPresencial extends Curso {

    private String sala;

    public CursoPresencial(String nome, int cargaHoraria, String sala) {
        super(null, nome, cargaHoraria);
        this.sala = sala;
    }

    public String getSala() {
        return sala;
    }

    @Override
    public String detalharCurso() {
        return "Curso Presencial: " + nome +
                " (" + cargaHoraria + "h) | Sala: " + sala +
                " | ID: " + (id != null ? id : "Gerando...");
    }
}