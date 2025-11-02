package co.edu.uceva.ovaservice.repository;


import co.edu.uceva.ovaservice.model.Ova;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface OvaRepository extends JpaRepository<Ova, Long> {
    List<Ova> findByTituloContainingIgnoreCase(String q);
}