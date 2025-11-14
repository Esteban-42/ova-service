package co.edu.uceva.ovaservice.service;

import co.edu.uceva.ovaservice.model.Ova;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class OvaService {

    private final List<Ova> ovas = new ArrayList<>();

    public OvaService() {

        ovas.add(new Ova(1L, "Método de Bisección", "Cálculo de raíces", 1L));
        ovas.add(new Ova(2L, "Cifrado César", "Cifrado por desplazamiento", 2L));
        ovas.add(new Ova(3L, "Escítala Espartana", "Técnica de transposición", 2L));
    }

    public List<Ova> obtenerOvasPorCurso(Long cursoId) {
        return ovas.stream()
                .filter(o -> o.getCursoId().equals(cursoId))
                .collect(Collectors.toList());
    }
}
