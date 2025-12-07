package service;

import model.Aluno;
import model.Curso;
import model.Professor;
import model.Turma;

import java.util.List;

public class RelatorioService {
    public void imprimirRelatorioAluno(Aluno a) {
        System.out.println(a.gerarRelatorio());
    }

    public void imprimirRelatorioProfessor(Professor p) {
        System.out.println(p.gerarRelatorio());
    }

    public void imprimirRelatorioCurso(Curso c) {
        System.out.println(c.gerarRelatorio());
    }

    public void imprimirResumoTurma(Turma t) {
        System.out.println(t.resumo());
    }

    public void imprimirRelatoriosEmSequencia(List<Object> itens) {
        for (Object o : itens) {
            if (o instanceof Aluno a) System.out.println(a.gerarRelatorio());
            else if (o instanceof Professor p) System.out.println(p.gerarRelatorio());
            else if (o instanceof Curso c) System.out.println(c.gerarRelatorio());
            else if (o instanceof Turma t) System.out.println(t.resumo());
        }
    }
}
