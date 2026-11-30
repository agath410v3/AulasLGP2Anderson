package br.edu.ifsp.projeto_persistencia_chamadas.controller;

import br.edu.ifsp.projeto_persistencia_chamadas.dto.ChamadoAtualizacaoDTO;
import br.edu.ifsp.projeto_persistencia_chamadas.dto.ChamadoCadastroDTO;
import br.edu.ifsp.projeto_persistencia_chamadas.model.Chamado;
import br.edu.ifsp.projeto_persistencia_chamadas.service.ChamadoService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/chamados")
public class ChamadoRestController {

    private final ChamadoService chamadoService;

    public ChamadoRestController(ChamadoService chamadoService) {
        this.chamadoService = chamadoService;
    }

    @GetMapping
    public List<Chamado> listar() {
        return chamadoService.listarTodos();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Chamado> buscarPorId(@PathVariable Long id) {
        Chamado chamado = chamadoService.buscarPorId(id);
        if (chamado == null) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(chamado);
    }

    @PostMapping
    public ResponseEntity<Chamado> criar(@RequestBody ChamadoCadastroDTO dto) {
        Chamado criado = chamadoService.salvarNovoChamado(dto);
        return ResponseEntity.status(201).body(criado);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Chamado> atualizar(@PathVariable Long id, @RequestBody ChamadoAtualizacaoDTO dto) {
        Chamado atualizado = chamadoService.atualizarDados(id, dto);
        if (atualizado == null) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(atualizado);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> excluir(@PathVariable Long id) {
        if (!chamadoService.existe(id)) {
            return ResponseEntity.notFound().build();
        }
        chamadoService.excluir(id);
        return ResponseEntity.noContent().build();
    }
}