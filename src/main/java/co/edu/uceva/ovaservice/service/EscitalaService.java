package co.edu.uceva.ovaservice.service;

import org.springframework.stereotype.Service;

@Service
public class EscitalaService {

    static {
        System.load(System.getProperty("user.dir") + "/src/main/resources/native/escitala.dll");
    }

    // Declaración de métodos nativos
    public native String cifrar(String mensaje, int filas);
    public native String descifrar(String mensaje, int filas);

}