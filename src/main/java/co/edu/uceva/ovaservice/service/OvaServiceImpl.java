package co.edu.uceva.ovaservice.service;

import co.edu.uceva.ovaservice.model.Ova;
import co.edu.uceva.ovaservice.repository.OvaRepository;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;

@Service
public class OvaServiceImpl implements OvaService {
    private final OvaRepository repo;

    public OvaServiceImpl(OvaRepository repo) { this.repo = repo; }

    @Override
    public Ova create(Ova ova) { return repo.save(ova); }

    @Override
    public List<Ova> findAll(String q) {
        if (q == null || q.isBlank()) return repo.findAll();
        return repo.findByTituloContainingIgnoreCase(q);
    }

    @Override
    public Optional<Ova> findById(Long id) { return repo.findById(id); }

    @Override
    public Ova update(Long id, Ova ova) {
        return repo.findById(id).map(existing -> {
            existing.setTitulo(ova.getTitulo());
            existing.setDescripcion(ova.getDescripcion());
            existing.setAutor(ova.getAutor());
            existing.setUrl(ova.getUrl());
            return repo.save(existing);
        }).orElseThrow(() -> new RuntimeException("OVA no encontrado"));
    }

    @Override
    public void delete(Long id) { repo.deleteById(id); }
}