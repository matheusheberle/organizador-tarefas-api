package br.unipar.backend.organizadortarefasapi.dtos;

public record LoginResponse(String accessToken, String tokenType, long expiresIn) {
}

