package br.unipar.backend.organizadortarefasapi.service;

import br.unipar.backend.organizadortarefasapi.dtos.TarefaRequest;
import br.unipar.backend.organizadortarefasapi.dtos.TarefaResponse;
import br.unipar.backend.organizadortarefasapi.model.Categoria;
import br.unipar.backend.organizadortarefasapi.model.Tarefa;
import br.unipar.backend.organizadortarefasapi.repository.CategoriaRepository;
import br.unipar.backend.organizadortarefasapi.repository.TarefaRepository;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@Service
@Transactional
public class TarefaService {

    private final TarefaRepository tarefaRepository;
    private final CategoriaRepository categoriaRepository;

    public TarefaService(TarefaRepository tarefaRepository, CategoriaRepository categoriaRepository) {
        this.tarefaRepository = tarefaRepository;
        this.categoriaRepository = categoriaRepository;
    }

    public List<TarefaResponse> listar() {
        return tarefaRepository.findAll().stream().map(TarefaResponse::from).toList();
    }

    public TarefaResponse buscar(Integer id) {
        return TarefaResponse.from(obter(id));
    }

    public List<TarefaResponse> listarPorCategoria(Integer categoriaId) {
        obterCategoria(categoriaId);
        return tarefaRepository.findByCategoriaIdOrderByIdAsc(categoriaId).stream()
                .map(TarefaResponse::from)
                .toList();
    }

    public List<TarefaResponse> buscarComFiltros(String titulo, Boolean concluida) {
        String filtroTitulo = titulo == null || titulo.isBlank() ? null : titulo.trim();
        return tarefaRepository.filtrar(filtroTitulo, concluida).stream()
                .map(TarefaResponse::from)
                .toList();
    }

    public TarefaResponse criar(TarefaRequest request) {
        Categoria categoria = obterCategoria(request.categoriaId());
        Tarefa tarefa = new Tarefa();
        tarefa.setTitulo(request.titulo().trim());
        tarefa.setDescricao(request.descricao());
        tarefa.setConcluida(request.concluida() == null ? false : request.concluida());
        tarefa.setCategoria(categoria);
        return TarefaResponse.from(tarefaRepository.save(tarefa));
    }

    public TarefaResponse atualizar(Integer id, TarefaRequest request) {
        Tarefa tarefa = obter(id);
        Categoria categoria = obterCategoria(request.categoriaId());
        tarefa.setTitulo(request.titulo().trim());
        tarefa.setDescricao(request.descricao());
        if (request.concluida() != null) {
            tarefa.setConcluida(request.concluida());
        }
        tarefa.setCategoria(categoria);
        return TarefaResponse.from(tarefaRepository.save(tarefa));
    }

    public void excluir(Integer id) {
        tarefaRepository.delete(obter(id));
    }

    private Tarefa obter(Integer id) {
        return tarefaRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Tarefa não encontrada"));
    }

    private Categoria obterCategoria(Integer id) {
        return categoriaRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Categoria não encontrada"));
    }
}



