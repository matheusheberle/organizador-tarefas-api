package br.unipar.backend.organizadortarefasapi.service;

import br.unipar.backend.organizadortarefasapi.dtos.LoginRequest;
import br.unipar.backend.organizadortarefasapi.dtos.LoginResponse;
import br.unipar.backend.organizadortarefasapi.dtos.UsuarioRequest;
import br.unipar.backend.organizadortarefasapi.dtos.UsuarioResponse;
import br.unipar.backend.organizadortarefasapi.model.Perfil;
import br.unipar.backend.organizadortarefasapi.model.Usuario;
import br.unipar.backend.organizadortarefasapi.repository.UsuarioRepository;
import org.springframework.http.HttpStatus;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.oauth2.jose.jws.MacAlgorithm;
import org.springframework.security.oauth2.jwt.JwsHeader;
import org.springframework.security.oauth2.jwt.JwtClaimsSet;
import org.springframework.security.oauth2.jwt.JwtEncoder;
import org.springframework.security.oauth2.jwt.JwtEncoderParameters;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.time.Instant;
import java.time.temporal.ChronoUnit;

@Service
public class AuthService {

    private static final long TOKEN_DURATION_SECONDS = 900;

    private final UsuarioRepository usuarioRepository;
    private final UserDetailsService users;
    private final PasswordEncoder passwords;
    private final JwtEncoder jwtEncoder;

    public AuthService(UsuarioRepository usuarioRepository,
                       UserDetailsService users,
                       PasswordEncoder passwords,
                       JwtEncoder jwtEncoder) {
        this.usuarioRepository = usuarioRepository;
        this.users = users;
        this.passwords = passwords;
        this.jwtEncoder = jwtEncoder;
    }

    public UsuarioResponse registrar(UsuarioRequest request) {
        String nomeUsuario = request.usuario().trim();
        if (usuarioRepository.existsByUsuario(nomeUsuario)) {
            throw new ResponseStatusException(HttpStatus.CONFLICT, "Este nome de usuário já está cadastrado");
        }

        Perfil perfil = usuarioRepository.count() == 0 ? Perfil.ADMIN : Perfil.COMUM;
        Usuario usuario = new Usuario(
                request.nome().trim(),
                nomeUsuario,
                passwords.encode(request.senha()),
                perfil
        );
        return UsuarioResponse.from(usuarioRepository.save(usuario));
    }

    public LoginResponse login(LoginRequest request) {
        UserDetails user;
        try {
            user = users.loadUserByUsername(request.usuario());
        } catch (UsernameNotFoundException ex) {
            throw new BadCredentialsException("Usuário ou senha inválidos");
        }

        if (!passwords.matches(request.senha(), user.getPassword())) {
            throw new BadCredentialsException("Usuário ou senha inválidos");
        }

        Instant agora = Instant.now();
        var papeis = user.getAuthorities().stream()
                .map(authority -> authority.getAuthority().replace("ROLE_", ""))
                .toList();

        JwtClaimsSet claims = JwtClaimsSet.builder()
                .issuer("organizador-tarefas")
                .issuedAt(agora)
                .expiresAt(agora.plus(TOKEN_DURATION_SECONDS, ChronoUnit.SECONDS))
                .subject(user.getUsername())
                .claim("roles", papeis)
                .build();

        JwsHeader header = JwsHeader.with(MacAlgorithm.HS256).build();
        String token = jwtEncoder.encode(JwtEncoderParameters.from(header, claims)).getTokenValue();
        return new LoginResponse(token, "Bearer", TOKEN_DURATION_SECONDS);
    }
}

