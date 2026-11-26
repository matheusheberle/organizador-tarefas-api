package br.unipar.backend.organizadortarefasapi.service;

import br.unipar.backend.organizadortarefasapi.dtos.CategoriaRequest;
import br.unipar.backend.organizadortarefasapi.dtos.CategoriaResponse;
import br.unipar.backend.organizadortarefasapi.model.Categoria;
import br.unipar.backend.organizadortarefasapi.repository.CategoriaRepository;
import br.unipar.backend.organizadortarefasapi.repository.TarefaRepository;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@Service
@Transactional
public class CategoriaService {

    private final CategoriaRepository categoriaRepository;
    private final TarefaRepository tarefaRepository;

    public CategoriaService(CategoriaRepository categoriaRepository, TarefaRepository tarefaRepository) {
        this.categoriaRepository = categoriaRepository;
        this.tarefaRepository = tarefaRepository;
    }

    public List<CategoriaResponse> listar() {
        return categoriaRepository.findAll().stream()
                .map(CategoriaResponse::from)
                .toList();
    }

    public CategoriaResponse buscar(Integer id) {
        return CategoriaResponse.from(obter(id));
    }

    public CategoriaResponse criar(CategoriaRequest request) {
        String nome = request.nome().trim();
        if (categoriaRepository.existsByNomeIgnoreCase(nome)) {
            throw new ResponseStatusException(HttpStatus.CONFLICT, "Já existe uma categoria com esse nome");
        }

        Categoria categoria = new Categoria();
        categoria.setNome(nome);
        categoria.setDescricao(request.descricao());

        Categoria salva = categoriaRepository.save(categoria);
        return CategoriaResponse.from(salva);
    }

    public CategoriaResponse atualizar(Integer id, CategoriaRequest request) {
        Categoria categoria = obter(id);
        String nome = request.nome().trim();
        if (categoriaRepository.existsByNomeIgnoreCaseAndIdNot(nome, id)) {
            throw new ResponseStatusException(HttpStatus.CONFLICT, "Já existe uma categoria com esse nome");
        }

        categoria.setNome(nome);
        categoria.setDescricao(request.descricao());
        return CategoriaResponse.from(categoriaRepository.save(categoria));
    }

    public void excluir(Integer id) {
        Categoria categoria = obter(id);
        if (tarefaRepository.existsByCategoriaId(id)) {
            throw new ResponseStatusException(HttpStatus.CONFLICT,
                    "Não é possível excluir uma categoria que possui tarefas");
        }
        categoriaRepository.delete(categoria);
    }

    private Categoria obter(Integer id) {
        return categoriaRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND,
                        "Categoria não encontrada"));
    }
}



