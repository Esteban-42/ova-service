package co.edu.uceva.ovaservice.service;

import org.springframework.stereotype.Service;

@Service
public class BiseccionService {

    static {
        System.load(System.getProperty("user.dir") + "/src/main/resources/native/biseccion.dll");
    }

    // Método nativo implementado en C
    public native double metodoBiseccion(String funcion, double a, double b, double tolerancia, int iterMax);
}



