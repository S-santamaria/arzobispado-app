package com.arzobispado.backend.controller;

import com.arzobispado.backend.dto.CambiarEstadoRequest;
import com.arzobispado.backend.dto.RecintoRequest;
import com.arzobispado.backend.model.Recinto;
import com.arzobispado.backend.service.RecintoService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/recintos")
public class RecintoController {

    private final RecintoService recintoService;

    public RecintoController(RecintoService recintoService) {
        this.recintoService = recintoService;
    }

    @GetMapping
    public List<Recinto> listar() {
        return recintoService.listar();
    }

    @GetMapping("/{id}")
    public Recinto obtener(@PathVariable Long id) {
        return recintoService.obtener(id);
    }

    @PostMapping
    @PreAuthorize("hasRole('ENCARGADO')")
    public ResponseEntity<Recinto> crear(@Valid @RequestBody RecintoRequest request) {
        return ResponseEntity.ok(recintoService.crear(request));
    }

    @PutMapping("/{id}")
    @PreAuthorize("hasRole('ENCARGADO')")
    public Recinto actualizar(@PathVariable Long id, @Valid @RequestBody RecintoRequest request) {
        return recintoService.actualizar(id, request);
    }

    @PatchMapping("/{id}/estado")
    @PreAuthorize("hasRole('ENCARGADO')")
    public Recinto cambiarEstado(@PathVariable Long id, @Valid @RequestBody CambiarEstadoRequest request) {
        return recintoService.cambiarEstado(id, request.getEstado());
    }

    @DeleteMapping("/{id}")
    @PreAuthorize("hasRole('ENCARGADO')")
    public ResponseEntity<Void> eliminar(@PathVariable Long id) {
        recintoService.eliminar(id);
        return ResponseEntity.noContent().build();
    }
}
