package co.edu.uceva.ovaservice.model;

import java.util.List;

public class BiseccionResponse {
    private String curso;
    private String metodo;
    private String funcion;
    private double raizAproximada;
    private List<IteracionBiseccion> iteraciones;
    private boolean convergio;
    private String mensaje;

    // Constructores
    public BiseccionResponse() {}

    public BiseccionResponse(String curso, String metodo, String funcion,
                             double raizAproximada, List<IteracionBiseccion> iteraciones,
                             boolean convergio, String mensaje) {
        this.curso = curso;
        this.metodo = metodo;
        this.funcion = funcion;
        this.raizAproximada = raizAproximada;
        this.iteraciones = iteraciones;
        this.convergio = convergio;
        this.mensaje = mensaje;
    }

    // Getters y Setters
    public String getCurso() { return curso; }
    public void setCurso(String curso) { this.curso = curso; }

    public String getMetodo() { return metodo; }
    public void setMetodo(String metodo) { this.metodo = metodo; }

    public String getFuncion() { return funcion; }
    public void setFuncion(String funcion) { this.funcion = funcion; }

    public double getRaizAproximada() { return raizAproximada; }
    public void setRaizAproximada(double raizAproximada) { this.raizAproximada = raizAproximada; }

    public List<IteracionBiseccion> getIteraciones() { return iteraciones; }
    public void setIteraciones(List<IteracionBiseccion> iteraciones) { this.iteraciones = iteraciones; }

    public boolean isConvergio() { return convergio; }
    public void setConvergio(boolean convergio) { this.convergio = convergio; }

    public String getMensaje() { return mensaje; }
    public void setMensaje(String mensaje) { this.mensaje = mensaje; }
}