package com.PARCIAL1.SIS414.service;

import com.PARCIAL1.SIS414.dto.v1.Curso;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicLong;

@Service
public class CursoService {

    private final List<Curso> cursos = new ArrayList<>();
    private final AtomicLong idGenerator = new AtomicLong(1);

    public CursoService() {
        cursos.add(new Curso(idGenerator.getAndIncrement(), "Programacion II", 40, "Intermedio", "Ing. Clever Bravo", 350.0));
        cursos.add(new Curso(idGenerator.getAndIncrement(), "Bases de Datos", 30, "Basico", "Ing. Jesus Lopez Quentasi", 250.0));
        cursos.add(new Curso(idGenerator.getAndIncrement(), "Tecnologias Emergentes", 60, "Avanzado", "Ing. Javier Choque", 500.0));
    }

    public List<Curso> getAllCursos() {
        return cursos;
    }

    public Curso getCursoById(Long id) {
        return cursos.stream()
                .filter(c -> c.getId().equals(id))
                .findFirst()
                .orElse(null);
    }

    public Curso addCurso(Curso curso) {
        curso.setId(idGenerator.getAndIncrement());
        cursos.add(curso);
        return curso;
    }

    public Curso updateCurso(Long id, Curso updated) {
        for (int i = 0; i < cursos.size(); i++) {
            if (cursos.get(i).getId().equals(id)) {
                updated.setId(id);
                cursos.set(i, updated);
                return updated;
            }
        }
        return null;
    }

    public boolean deleteCurso(Long id) {
        return cursos.removeIf(c -> c.getId().equals(id));
    }
}
