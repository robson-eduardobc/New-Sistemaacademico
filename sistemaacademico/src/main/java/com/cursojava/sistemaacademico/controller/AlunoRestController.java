package com.cursojava.sistemaacademico.controller;

import java.util.List;
import java.util.Map;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.cursojava.sistemaacademico.model.Aluno;
import com.cursojava.sistemaacademico.model.Nota;
import com.cursojava.sistemaacademico.service.AlunoService;

@RestController
@RequestMapping("/api/alunos")
public class AlunoRestController {

    private final AlunoService alunoService;

    public AlunoRestController(AlunoService alunoService) {
        this.alunoService = alunoService;
    }

    @GetMapping
    public List<Aluno> listar() {
        return alunoService.listarTodos();
    }

    @GetMapping("/{id}")
    public Aluno buscarporId(@PathVariable Long id) {
        return alunoService.buscarPorId(id);
    }

    // Retornar as notas de um aluno...
    @GetMapping("{id}/notas")
    public List<Nota> listarNotas(@PathVariable Long id) {
        Aluno aluno = alunoService.buscarPorId(id);

        if (aluno == null) {
            return List.of();
        }
        return aluno.getNotas();
    }

    @GetMapping("{id}/media")
    public Map<String, Object> consultarMedia(@PathVariable Long id) {
        Aluno aluno = alunoService.buscarPorId(id);

        if (aluno == null) {
            return Map.of("erro", "Aluno não encontrado");
        }

        return Map.of(
                "nome", aluno.getNome(),
                "media", aluno.getMedia(),
                "situacao", aluno.getSituacao());
    }
}
