package model;

public class Curso {
    private String nome;
    private String codigo;
    private int cargaHoraria;

    public Curso(String nome, String codigo, int cargaHoraria) {
        this.nome = nome;
        this.codigo = codigo;
        this.cargaHoraria = cargaHoraria;
    }

    public String getNome() {
        return nome;
    }

    public String getCodigo() {
        return codigo;
    }

    public int getCargaHoraria() {
        return cargaHoraria;
    }

    public String detalharCurso() {
        return String.format("Curso: %s (%s) | Carga Horária: %d h", nome, codigo, cargaHoraria);
    }

    public String gerarRelatorio() {
        return detalharCurso();
    }
}
