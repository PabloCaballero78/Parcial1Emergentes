package com.PARCIAL1.SIS414.controller.v1;

import com.PARCIAL1.SIS414.dto.v1.Curso;
import com.PARCIAL1.SIS414.service.CursoService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@RestController
@RequestMapping("/api/v1/cursos")
@Tag(name = "Cursos", description = "OPERACIONES")
public class CursoControladoresAPI {

    private final CursoService cursoService;

    public CursoControladoresAPI(CursoService cursoService) {
        this.cursoService = cursoService;
    }

    @Operation(summary = "Obtener todos los cursos")
    @ApiResponse(responseCode = "200", description = "Lista de cursos devueltos")
    @GetMapping
    public List<Curso> getAllCursos() {
        return cursoService.getAllCursos();
    }

    @Operation(summary = "Obtener un curso por ID")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Curso encontrado"),
            @ApiResponse(responseCode = "404", description = "Curso no encontrado")
    })
    @GetMapping("/{id}")
    public Curso getCurso(@PathVariable Long id)
    {
        Curso curso = cursoService.getCursoById(id);
        if (curso == null) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Curso no encontrado");
        }
        return curso;
    }

    @Operation(summary = "Agregar un nuevo curso")
    @ApiResponses({
            @ApiResponse(responseCode = "201", description = "Curso creado"),
            @ApiResponse(responseCode = "400", description = "Entrada no valida")
    })
    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Curso postCurso(@RequestBody Curso curso)
    {
        if (curso.getNombre() == null || curso.getInstructor() == null || curso.getDuracion() <= 0) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Invalid curso data");
        }
        return cursoService.addCurso(curso);
    }

    @Operation(summary = "Actualizar un curso por ID")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Curso updated"),
            @ApiResponse(responseCode = "404", description = "Curso not found")
    })
    @PutMapping("/{id}")
    public Curso putCurso(@PathVariable Long id, @RequestBody Curso curso)
    {
        Curso updated = cursoService.updateCurso(id, curso);
        if (updated == null) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Curso not found");
        }
        return updated;
    }

    @Operation(summary = "Eliminar el curso por ID")
    @ApiResponses({
            @ApiResponse(responseCode = "204", description = "Curso eliminado"),
            @ApiResponse(responseCode = "404", description = "Curso no encontrado")
    })
    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deleteCurso(@PathVariable Long id)
    {
        boolean deleted = cursoService.deleteCurso(id);
        if (!deleted) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Curso no encontrado");
        }
    }
}
