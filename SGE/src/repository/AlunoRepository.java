package repository;

import model.Aluno;

public class AlunoRepository extends BaseRepository<Aluno> {
    public Aluno getByMatricula(String matricula) {
        return listAll().stream()
                .filter(a -> a.getMatricula().equals(matricula))
                .findFirst()
                .orElse(null);
    }
}
