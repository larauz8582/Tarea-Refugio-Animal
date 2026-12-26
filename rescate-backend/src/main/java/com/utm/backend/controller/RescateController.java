package com.utm.backend.controller;

import com.utm.backend.model.Rescate;
import com.utm.backend.repository.RescateRepository;
import jakarta.validation.Valid;
import java.util.List;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * Controlador REST para gestionar el registro de rescates de animales.
 */
@RestController
@RequestMapping("/api/rescates")
@CrossOrigin(origins = "*")
public class RescateController {

    private final RescateRepository rescateRepository;

    // Inyección de dependencias por constructor
    public RescateController(RescateRepository rescateRepository) {
        this.rescateRepository = rescateRepository;
    }

    // GET /api/rescates -> lista todos los rescates registrados
    @GetMapping
    public List<Rescate> listarTodos() {
        return rescateRepository.findAll();
    }

    // GET /api/rescates/{id} -> obtiene un rescate por su ID (404 si no existe)
    @GetMapping("/{id}")
    public ResponseEntity<Rescate> obtenerPorId(@PathVariable Long id) {
        return rescateRepository.findById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    // POST /api/rescates -> registra un nuevo rescate y devuelve 201 Created
    @PostMapping
    public ResponseEntity<Rescate> crear(@Valid @RequestBody Rescate rescate) {
        // Evita sobrescribir un registro existente si el cliente envía un ID
        rescate.setId(null);
        Rescate guardado = rescateRepository.save(rescate);
        return ResponseEntity.status(HttpStatus.CREATED).body(guardado);
    }

    // PUT /api/rescates/{id} -> actualiza datos o estado de un rescate existente (404 si no existe)
    @PutMapping("/{id}")
    public ResponseEntity<Rescate> actualizar(
            @PathVariable Long id,
            @Valid @RequestBody Rescate datosActualizados) {
        return rescateRepository.findById(id)
                .map(existente -> {
                    existente.setTitulo(datosActualizados.getTitulo());
                    existente.setDescripcion(datosActualizados.getDescripcion());
                    existente.setCategoria(datosActualizados.getCategoria());
                    existente.setUrgencia(datosActualizados.getUrgencia());
                    existente.setFechaRescate(datosActualizados.getFechaRescate());
                    existente.setFechaAdopcion(datosActualizados.getFechaAdopcion());
                    existente.setEstado(datosActualizados.getEstado());
                    Rescate actualizado = rescateRepository.save(existente);
                    return ResponseEntity.ok(actualizado);
                })
                .orElse(ResponseEntity.notFound().build());
    }

    // DELETE /api/rescates/{id} -> elimina un rescate por ID (204 o 404 si no existe)
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable Long id) {
        if (!rescateRepository.existsById(id)) {
            return ResponseEntity.notFound().build();
        }
        rescateRepository.deleteById(id);
        return ResponseEntity.noContent().build();
    }
}
