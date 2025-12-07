package repository;

import model.Professor;

public class ProfessorRepository extends BaseRepository<Professor> {
    public Professor getByRegistro(String registro) {
        return listAll().stream()
                .filter(p -> p.getRegistro().equals(registro))
                .findFirst()
                .orElse(null);
    }
}
