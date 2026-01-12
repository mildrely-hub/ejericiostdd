// src/main/java/com/citasmedicas/agendamiento/controller/CitaController.java
package com.citasmedicas.agendamiento.controller;

import com.citasmedicas.agendamiento.dto.CitaDTO;
import com.citasmedicas.agendamiento.service.CitaService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/citas")
@RequiredArgsConstructor
@Tag(name = "Citas", description = "Gestión de citas médicas")
@SecurityRequirement(name = "bearerAuth")
public class CitaController {

    private final CitaService citaService;

    // ... otros métodos existentes ...

    @Operation(summary = "Obtener citas por médico")
    @GetMapping("/medico/{medicoId}")
    @PreAuthorize("hasRole('MEDICO') or hasRole('ADMINISTRADOR')")
    public ResponseEntity<List<CitaDTO.Response>> getCitasByMedico(@PathVariable Integer medicoId) {
        try {
            List<CitaDTO.Response> citas = citaService.obtenerPorMedico(medicoId)
                    .stream()
                    .map(CitaDTO.Response::fromEntity)
                    .collect(Collectors.toList());
            return ResponseEntity.ok(citas);
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
    }

    @Operation(summary = "Cambiar estado de cita")
    @PatchMapping("/{id}/estado")
    @PreAuthorize("hasAnyRole('MEDICO', 'ADMINISTRADOR')")
    public ResponseEntity<?> cambiarEstadoCita(
            @PathVariable Integer id,
            @RequestBody EstadoRequest request) {

        try {
            com.citasmedicas.agendamiento.entity.Cita citaActualizada;

            switch (request.getEstado().toUpperCase()) {
                case "CONFIRMADA":
                    citaActualizada = citaService.confirmarCita(id);
                    break;
                case "CANCELADA":
                    citaActualizada = citaService.cancelarCita(id);
                    break;
                case "COMPLETADA":
                    citaActualizada = citaService.completarCita(id);
                    break;
                case "EN_PROCESO":
                    citaActualizada = citaService.actualizarCita(id,
                            com.citasmedicas.agendamiento.entity.Cita.builder()
                                    .estado(com.citasmedicas.agendamiento.entity.Cita.Estado.EN_PROCESO)
                                    .build());
                    break;
                default:
                    return ResponseEntity.badRequest().body("Estado no válido");
            }

            return ResponseEntity.ok(CitaDTO.Response.fromEntity(citaActualizada));
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }

    // Clase interna para el request
    @lombok.Data
    @lombok.NoArgsConstructor
    @lombok.AllArgsConstructor
    public static class EstadoRequest {
        private String estado;
    }
}