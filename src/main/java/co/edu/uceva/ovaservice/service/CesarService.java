package co.edu.uceva.ovaservice.service;

import org.springframework.stereotype.Service;

@Service
public class CesarService {

    static {
        System.load(System.getProperty("user.dir") + "/src/main/resources/native/cesar.dll");
    }

    public native String cifrar(String mensaje, int clave);
    public native String descifrar(String mensaje, int clave);
}
