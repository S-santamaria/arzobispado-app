package com.arzobispado.backend.controller;

import com.arzobispado.backend.dto.VisitaRequest;
import com.arzobispado.backend.model.Usuario;
import com.arzobispado.backend.model.Visita;
import com.arzobispado.backend.repository.UsuarioRepository;
import com.arzobispado.backend.service.VisitaService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/visitas")
public class VisitaController {

    private final VisitaService visitaService;
    private final UsuarioRepository usuarioRepository;

    public VisitaController(VisitaService visitaService, UsuarioRepository usuarioRepository) {
        this.visitaService = visitaService;
        this.usuarioRepository = usuarioRepository;
    }

    @GetMapping("/mias")
    public List<Visita> misVisitas(Authentication authentication) {
        Usuario usuario = usuarioActual(authentication);
        return visitaService.listarPorUsuario(usuario.getId());
    }

    @PostMapping
    public ResponseEntity<Visita> agendar(@Valid @RequestBody VisitaRequest request, Authentication authentication) {
        Usuario usuario = usuarioActual(authentication);
        return ResponseEntity.ok(visitaService.agendar(request, usuario));
    }

    @PatchMapping("/{id}/cancelar")
    public Visita cancelar(@PathVariable Long id) {
        return visitaService.cancelar(id);
    }

    private Usuario usuarioActual(Authentication authentication) {
        return usuarioRepository.findByCorreo(authentication.getName())
                .orElseThrow(() -> new IllegalStateException("Usuario autenticado no encontrado"));
    }
}
