package co.edu.uceva.ovaservice.controller;

import co.edu.uceva.ovaservice.model.BiseccionRequest;
import co.edu.uceva.ovaservice.model.CifradoRequest;
import co.edu.uceva.ovaservice.model.Ova;
import co.edu.uceva.ovaservice.model.BiseccionResponse;
import co.edu.uceva.ovaservice.service.BiseccionService;
import co.edu.uceva.ovaservice.service.CesarService;
import co.edu.uceva.ovaservice.service.EscitalaService;
import co.edu.uceva.ovaservice.service.OvaService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@CrossOrigin(origins = "http://localhost:4200")
@RestController
@RequestMapping("/api/ova")
public class OvaController {

    @Autowired
    private BiseccionService biseccionService;

    @Autowired
    private CesarService cesarService;

    @Autowired
    private EscitalaService escitalaService;

    @Autowired
    private OvaService ovaService;

    @GetMapping("/curso/{cursoId}")
    public List<Ova> obtenerOvasPorCurso(@PathVariable Long cursoId) {
        return ovaService.obtenerOvasPorCurso(cursoId);
    }

    @GetMapping("/ping")
    public String ping() {
        return "OVA-SERVICE OK";
    }

    @PostMapping("/analisis-numerico")
    public BiseccionResponse metodoBiseccion(@RequestBody BiseccionRequest request) {
        return biseccionService.metodoBiseccion(
                request.getFuncion(),
                request.getA(),
                request.getB(),
                request.getTolerancia(),
                request.getIteraciones()
        );
    }

    @PostMapping("/matematicas-discretas")
    public Map<String, Object> procesarCifrado(@RequestBody CifradoRequest request) {
        Map<String, Object> respuesta = new HashMap<>();
        String resultado = "";

        String tipo = request.getTipo().toLowerCase();
        String operacion = request.getOperacion().toLowerCase();

        switch (tipo) {
            case "cesar":
                resultado = operacion.equals("cifrar")
                        ? cesarService.cifrar(request.getMensaje(), request.getClave())
                        : cesarService.descifrar(request.getMensaje(), request.getClave());
                break;

            case "escitala":
                resultado = operacion.equals("cifrar")
                        ? escitalaService.cifrar(request.getMensaje(), request.getFilas())
                        : escitalaService.descifrar(request.getMensaje(), request.getFilas());
                break;

            default:
                resultado = "Tipo de OVA no reconocido";
        }

        respuesta.put("curso", "Matemáticas Discretas I");
        respuesta.put("tipo", request.getTipo());
        respuesta.put("operacion", request.getOperacion());
        respuesta.put("resultado", resultado);

        return respuesta;
    }
}