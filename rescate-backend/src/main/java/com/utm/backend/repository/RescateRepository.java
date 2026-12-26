package com.utm.backend.repository;

import com.utm.backend.model.Rescate;
import org.springframework.data.jpa.repository.JpaRepository;

/**
 * Repositorio JPA para operaciones CRUD sobre la entidad Rescate.
 */
public interface RescateRepository extends JpaRepository<Rescate, Long> {
}
