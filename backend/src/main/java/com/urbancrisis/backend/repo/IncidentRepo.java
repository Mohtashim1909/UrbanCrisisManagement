package com.urbancrisis.backend.repo;

import com.urbancrisis.backend.model.Incident;
import java.util.List;
import java.util.Optional;

public interface IncidentRepo {
    Incident save(Incident incident);
    List<Incident> findAll();
    Optional<Incident> findById(Long id);
}
