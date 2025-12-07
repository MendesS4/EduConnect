package service;

import model.*;
import repository.TurmaRepository;

public class TurmaService {
    private final TurmaRepository turmaRepo;

    public TurmaService(TurmaRepository turmaRepo) {
        this.turmaRepo = turmaRepo;
    }

    public Turma criarTurma(String id, String codigo, Professor professor, Curso curso) {
        Turma t = new Turma(codigo, professor, curso);
        turmaRepo.add(id, t);
        return t;
    }

    public boolean associarAluno(Turma turma, Aluno aluno) {
        return turma != null && turma.adicionarAluno(aluno);
    }

    public boolean removerAluno(Turma turma, Aluno aluno) {
        return turma != null && turma.removerAluno(aluno);
    }
}
