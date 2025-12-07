package service;

import model.Avaliacao;
import model.Aluno;
import model.Turma;

public class AvaliacaoService {
    public Avaliacao registrarAvaliacao(String descricao, Aluno aluno, Turma turma) {
        Avaliacao av = new Avaliacao(descricao, aluno, turma);
        turma.adicionarAvaliacao(av);
        return av;
    }

    public boolean atribuirNota(Avaliacao av, double nota) {
        return av.atribuirNota(nota);
    }
}
