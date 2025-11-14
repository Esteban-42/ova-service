package co.edu.uceva.ovaservice.model;

public class BiseccionRequest {
    private String funcion;
    private double a;
    private double b;
    private double tolerancia;
    private int iteraciones;

    public String getFuncion() { return funcion; }
    public void setFuncion(String funcion) { this.funcion = funcion; }

    public double getA() { return a; }
    public void setA(double a) { this.a = a; }

    public double getB() { return b; }
    public void setB(double b) { this.b = b; }

    public double getTolerancia() { return tolerancia; }
    public void setTolerancia(double tolerancia) { this.tolerancia = tolerancia; }

    public int getIteraciones() { return iteraciones; }
    public void setIteraciones(int iteraciones) { this.iteraciones = iteraciones; }
}
