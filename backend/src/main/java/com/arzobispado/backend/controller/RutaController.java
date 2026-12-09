package com.arzobispado.backend.controller;

import com.arzobispado.backend.dto.RutaRequest;
import com.arzobispado.backend.model.RutaPatrimonial;
import com.arzobispado.backend.model.Usuario;
import com.arzobispado.backend.repository.UsuarioRepository;
import com.arzobispado.backend.service.RutaService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/rutas")
public class RutaController {

    private final RutaService rutaService;
    private final UsuarioRepository usuarioRepository;

    public RutaController(RutaService rutaService, UsuarioRepository usuarioRepository) {
        this.rutaService = rutaService;
        this.usuarioRepository = usuarioRepository;
    }

    @GetMapping
    public List<RutaPatrimonial> listar() {
        return rutaService.listar();
    }

    @GetMapping("/{id}")
    public RutaPatrimonial obtener(@PathVariable Long id) {
        return rutaService.obtener(id);
    }

    // Cualquier usuario autenticado (turista o colegio) puede armar su propia ruta.
    @PostMapping
    public ResponseEntity<RutaPatrimonial> crear(@Valid @RequestBody RutaRequest request, Authentication authentication) {
        Usuario usuario = usuarioRepository.findByCorreo(authentication.getName())
                .orElseThrow(() -> new IllegalStateException("Usuario autenticado no encontrado"));
        return ResponseEntity.ok(rutaService.crear(request, usuario));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable Long id) {
        rutaService.eliminar(id);
        return ResponseEntity.noContent().build();
    }
}
