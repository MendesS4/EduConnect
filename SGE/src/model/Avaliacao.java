package model;

public class Avaliacao {
    private Double nota; // encapsulada
    private String descricao;
    private Aluno aluno;
    private Turma turma;

    public Avaliacao(String descricao, Aluno aluno, Turma turma) {
        this.descricao = descricao;
        this.aluno = aluno;
        this.turma = turma;
    }

    public Double getNota() {
        return nota;
    }

    public String getDescricao() {
        return descricao;
    }

    public Aluno getAluno() {
        return aluno;
    }

    public Turma getTurma() {
        return turma;
    }

    public boolean atribuirNota(double valor) {
        if (valor < 0.0 || valor > 10.0) {
            return false;
        }
        this.nota = valor;
        return true;
    }
}
