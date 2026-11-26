package br.unipar.backend.organizadortarefasapi.dtos;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

public record TarefaRequest(
        @NotBlank(message = "O título da tarefa é obrigatório")
        @Size(max = 120, message = "O título deve ter no máximo 120 caracteres")
        String titulo,

        @Size(max = 500, message = "A descrição deve ter no máximo 500 caracteres")
        String descricao,

        Boolean concluida,

        @NotNull(message = "O ID da categoria é obrigatório")
        Integer categoriaId
) {
}

