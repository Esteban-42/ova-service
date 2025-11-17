package co.edu.uceva.ovaservice.model;

public class IteracionBiseccion {
    private int iteracion;
    private double a;
    private double b;
    private double c;
    private double fa;
    private double fc;
    private double error;

    // Constructores
    public IteracionBiseccion() {}

    public IteracionBiseccion(int iteracion, double a, double b, double c,
                              double fa, double fc, double error) {
        this.iteracion = iteracion;
        this.a = a;
        this.b = b;
        this.c = c;
        this.fa = fa;
        this.fc = fc;
        this.error = error;
    }

    // Getters y Setters
    public int getIteracion() { return iteracion; }
    public void setIteracion(int iteracion) { this.iteracion = iteracion; }

    public double getA() { return a; }
    public void setA(double a) { this.a = a; }

    public double getB() { return b; }
    public void setB(double b) { this.b = b; }

    public double getC() { return c; }
    public void setC(double c) { this.c = c; }

    public double getFa() { return fa; }
    public void setFa(double fa) { this.fa = fa; }

    public double getFc() { return fc; }
    public void setFc(double fc) { this.fc = fc; }

    public double getError() { return error; }
    public void setError(double error) { this.error = error; }
}
