package co.edu.uceva.ovaservice.service;

import co.edu.uceva.ovaservice.model.Ova;
import java.util.List;
import java.util.Optional;

public interface OvaService {
    Ova create(Ova ova);
    List<Ova> findAll(String q);
    Optional<Ova> findById(Long id);
    Ova update(Long id, Ova ova);
    void delete(Long id);
}