package repository;

import model.Curso;

public class CursoRepository extends BaseRepository<Curso> {
    public Curso getByCodigo(String codigo) {
        return listAll().stream()
                .filter(p -> p.getCodigo().equals(codigo))
                .findFirst()
                .orElse(null);
    }
}
