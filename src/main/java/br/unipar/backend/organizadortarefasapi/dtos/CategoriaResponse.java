package br.unipar.backend.organizadortarefasapi.dtos;

import br.unipar.backend.organizadortarefasapi.model.Categoria;

public record CategoriaResponse(Integer id, String nome, String descricao) {

    public static CategoriaResponse from(Categoria categoria) {
        return new CategoriaResponse(
                categoria.getId(),
                categoria.getNome(),
                categoria.getDescricao()
        );
    }
}

