package br.unipar.backend.organizadortarefasapi.dtos;

import br.unipar.backend.organizadortarefasapi.model.Tarefa;

public record TarefaResponse(
        Integer id,
        String titulo,
        String descricao,
        Boolean concluida,
        Integer categoriaId,
        String categoriaNome
) {

    public static TarefaResponse from(Tarefa tarefa) {
        return new TarefaResponse(
                tarefa.getId(),
                tarefa.getTitulo(),
                tarefa.getDescricao(),
                tarefa.getConcluida(),
                tarefa.getCategoria().getId(),
                tarefa.getCategoria().getNome()
        );
    }
}

