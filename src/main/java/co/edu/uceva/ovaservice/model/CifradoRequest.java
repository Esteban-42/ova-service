package co.edu.uceva.ovaservice.model;

public class CifradoRequest {
    private String mensaje;
    private String tipo;     // "cesar" o "escitala"
    private String operacion; // "cifrar" o "descifrar"
    private Integer clave;    // usado por César
    private Integer filas;    // usado por Escítala


    public String getMensaje() { return mensaje; }
    public void setMensaje(String mensaje) { this.mensaje = mensaje; }
    public String getTipo() { return tipo; }
    public void setTipo(String tipo) { this.tipo = tipo; }
    public String getOperacion() { return operacion; }
    public void setOperacion(String operacion) { this.operacion = operacion; }
    public Integer getClave() { return clave; }
    public void setClave(Integer clave) { this.clave = clave; }
    public Integer getFilas() { return filas; }
    public void setFilas(Integer filas) { this.filas = filas; }
}