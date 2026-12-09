package com.arzobispado.backend.controller;

import com.arzobispado.backend.dto.EventoRequest;
import com.arzobispado.backend.model.Evento;
import com.arzobispado.backend.service.EventoService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/eventos")
public class EventoController {

    private final EventoService eventoService;

    public EventoController(EventoService eventoService) {
        this.eventoService = eventoService;
    }

    @GetMapping
    public List<Evento> listar(@RequestParam(required = false) Long recintoId) {
        if (recintoId != null) {
            return eventoService.listarPorRecinto(recintoId);
        }
        return eventoService.listar();
    }

    @PostMapping
    @PreAuthorize("hasRole('ENCARGADO')")
    public ResponseEntity<Evento> crear(@Valid @RequestBody EventoRequest request) {
        return ResponseEntity.ok(eventoService.crear(request));
    }

    @DeleteMapping("/{id}")
    @PreAuthorize("hasRole('ENCARGADO')")
    public ResponseEntity<Void> eliminar(@PathVariable Long id) {
        eventoService.eliminar(id);
        return ResponseEntity.noContent().build();
    }
}
