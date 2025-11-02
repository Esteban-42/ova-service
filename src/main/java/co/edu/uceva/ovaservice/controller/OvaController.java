package co.edu.uceva.ovaservice.controller;


import co.edu.uceva.ovaservice.model.Ova;
import co.edu.uceva.ovaservice.service.OvaService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.net.URI;
import java.util.List;

@RestController
@RequestMapping("/api/ovas")
public class OvaController {
    private final OvaService service;
    public OvaController(OvaService service) { this.service = service; }

    @PostMapping
    public ResponseEntity<Ova> create(@RequestBody Ova ova) {
        Ova created = service.create(ova);
        return ResponseEntity.created(URI.create("/api/ovas/" + created.getId())).body(created);
    }

    @GetMapping
    public List<Ova> list(@RequestParam(value = "q", required = false) String q) {
        return service.findAll(q);
    }

    @GetMapping("/{id}")
    public ResponseEntity<Ova> getById(@PathVariable Long id) {
        return service.findById(id).map(ResponseEntity::ok).orElse(ResponseEntity.notFound().build());
    }

    @PutMapping("/{id}")
    public ResponseEntity<Ova> update(@PathVariable Long id, @RequestBody Ova ova) {
        try {
            return ResponseEntity.ok(service.update(id, ova));
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        }
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        service.delete(id);
        return ResponseEntity.noContent().build();
    }
}