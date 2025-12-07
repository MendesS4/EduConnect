package service;

import model.*;
import repository.*;

public class CadastroService {
    private final AlunoRepository alunoRepo;
    private final ProfessorRepository professorRepo;
    private final CursoRepository cursoRepo;

    public CadastroService(AlunoRepository alunoRepo, ProfessorRepository professorRepo, CursoRepository cursoRepo) {
        this.alunoRepo = alunoRepo;
        this.professorRepo = professorRepo;
        this.cursoRepo = cursoRepo;
    }

    public Aluno cadastrarAluno(String id, String nome, String login, String senha, String matricula, Curso curso) {
        Aluno a = new Aluno(nome, login, senha, matricula, curso);
        alunoRepo.add(id, a);
        return a;
    }

    public Professor cadastrarProfessor(String id, String nome, String login, String senha, String especialidade, String registro) {
        Professor p = new Professor(nome, login, senha, especialidade, registro);
        professorRepo.add(id, p);
        return p;
    }

    public Curso cadastrarCursoPresencial(String id, String nome, String codigo, int cargaHoraria, String sala) {
        CursoPresencial c = new CursoPresencial(nome, codigo, cargaHoraria, sala);
        cursoRepo.add(id, c);
        return c;
    }

    public Curso cadastrarCursoEAD(String id, String nome, String codigo, int cargaHoraria, String plataforma) {
        CursoEAD c = new CursoEAD(nome, codigo, cargaHoraria, plataforma);
        cursoRepo.add(id, c);
        return c;
    }
}
