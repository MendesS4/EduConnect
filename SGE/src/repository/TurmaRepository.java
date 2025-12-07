package repository;


import model.Turma;

public class TurmaRepository extends BaseRepository<Turma> {
    public Turma getByCodigo(String codigo) {
        return listAll().stream()
                .filter(a -> a.getCodigo().equals(codigo))
                .findFirst()
                .orElse(null);
    }
}
