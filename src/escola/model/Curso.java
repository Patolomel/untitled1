package escola.model;

public abstract class Curso implements Relatorio {

    protected String id;
    protected String nome;
    protected int cargaHoraria;

    public Curso(String id, String nome, int cargaHoraria) {
        this.id = id;
        this.nome = nome;
        this.cargaHoraria = cargaHoraria;
    }

    public String getId() {
        return id;
    }

    public String getNome() {
        return nome;
    }

    public int getCargaHoraria() { // <--- Novo Getter
        return cargaHoraria;
    }


    public abstract String detalharCurso();


    @Override
    public void gerarRelatorio() {
        System.out.println("RELATÓRIO DE CURSO:");
        System.out.println(detalharCurso());
        System.out.println("Carga Horária: " + cargaHoraria + " horas");
        System.out.println("-------------------------");
    }

    @Override
    public String toString() {
        return detalharCurso();
    }
}