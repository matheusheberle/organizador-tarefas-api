package br.unipar.backend.organizadortarefasapi.dtos;

import br.unipar.backend.organizadortarefasapi.model.Perfil;
import br.unipar.backend.organizadortarefasapi.model.Usuario;

public record UsuarioResponse(Long id, String nome, String usuario, Perfil perfil) {

    public static UsuarioResponse from(Usuario usuario) {
        return new UsuarioResponse(usuario.getId(), usuario.getNome(), usuario.getUsuario(), usuario.getPerfil());
    }
}

