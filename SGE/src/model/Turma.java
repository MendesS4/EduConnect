package model;

import java.util.ArrayList;
import java.util.List;

public class Turma {
    private String codigo;
    private Professor professor;
    private Curso curso;
    private final List<Aluno> listaAlunos = new ArrayList<>();
    private final List<Avaliacao> avaliacoes = new ArrayList<>();

    public Turma(String codigo, Professor professor, Curso curso) {
        this.codigo = codigo;
        this.professor = professor;
        this.curso = curso;
    }

    public String getCodigo() {
        return codigo;
    }

    public Professor getProfessor() {
        return professor;
    }

    public Curso getCurso() {
        return curso;
    }

    public List<Aluno> getListaAlunos() {
        return listaAlunos;
    }

    public List<Avaliacao> getAvaliacoes() {
        return avaliacoes;
    }

    public boolean adicionarAluno(Aluno aluno) {
        if (aluno == null) return false;
        if (listaAlunos.contains(aluno)) return false;
        return listaAlunos.add(aluno);
    }

    public boolean removerAluno(Aluno aluno) {
        return listaAlunos.remove(aluno);
    }

    public void adicionarAvaliacao(Avaliacao av) {
        if (av != null) {
            avaliacoes.add(av);
            av.getAluno().adicionarAvaliacao(av);
        }
    }

    public String resumo() {
        return String.format("Turma %s | Professor: %s | Curso: %s | Alunos: %d",
                codigo,
                professor != null ? professor.getNome() : "-",
                curso != null ? curso.getNome() : "-",
                listaAlunos.size());
    }
}
