package model;

import java.util.ArrayList;
import java.util.List;

public class Aluno extends Usuario {
    private String matricula;
    private Curso curso;
    private final List<Avaliacao> avaliacoes = new ArrayList<>();

    public Aluno(String nome, String login, String senha, String matricula, Curso curso) {
        super(nome, login, senha);
        this.matricula = matricula;
        this.curso = curso;
    }

    public String getMatricula() {
        return matricula;
    }

    public Curso getCurso() {
        return curso;
    }

    public List<Avaliacao> getAvaliacoes() {
        return avaliacoes;
    }

    public void adicionarAvaliacao(Avaliacao av) {
        if (av != null) {
            avaliacoes.add(av);
        }
    }

    @Override
    public String gerarRelatorio() {
        double media = avaliacoes.stream()
                .mapToDouble(a -> a.getNota() == null ? 0.0 : a.getNota())
                .average().orElse(0.0);
        return String.format("Relatório Aluno: %s | Matrícula: %s | Curso: %s | Avaliações: %d | Média: %.2f",
                getNome(), matricula, curso != null ? curso.getNome() : "-", avaliacoes.size(), media);
    }
}
