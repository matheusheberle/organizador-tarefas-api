package br.unipar.backend.organizadortarefasapi.controller;

import br.unipar.backend.organizadortarefasapi.dtos.TarefaRequest;
import br.unipar.backend.organizadortarefasapi.dtos.TarefaResponse;
import br.unipar.backend.organizadortarefasapi.service.TarefaService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.net.URI;
import java.util.List;

@RestController
@RequestMapping("/tarefas")
public class TarefaController {

    private final TarefaService tarefaService;

    public TarefaController(TarefaService tarefaService) {
        this.tarefaService = tarefaService;
    }

    @GetMapping
    public List<TarefaResponse> listar() {
        return tarefaService.listar();
    }

    @GetMapping("/filtro")
    public List<TarefaResponse> buscarComFiltros(
            @RequestParam(required = false) String titulo,
            @RequestParam(required = false) Boolean concluida) {
        return tarefaService.buscarComFiltros(titulo, concluida);
    }

    @GetMapping("/categoria/{categoriaId}")
    public List<TarefaResponse> listarPorCategoria(@PathVariable Integer categoriaId) {
        return tarefaService.listarPorCategoria(categoriaId);
    }

    @GetMapping("/{id}")
    public TarefaResponse buscar(@PathVariable Integer id) {
        return tarefaService.buscar(id);
    }

    @PostMapping
    public ResponseEntity<TarefaResponse> criar(@Valid @RequestBody TarefaRequest request) {
        TarefaResponse resposta = tarefaService.criar(request);
        return ResponseEntity.created(URI.create("/tarefas/" + resposta.id())).body(resposta);
    }

    @PutMapping("/{id}")
    public TarefaResponse atualizar(@PathVariable Integer id,
                                    @Valid @RequestBody TarefaRequest request) {
        return tarefaService.atualizar(id, request);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> excluir(@PathVariable Integer id) {
        tarefaService.excluir(id);
        return ResponseEntity.status(HttpStatus.NO_CONTENT).build();
    }
}

