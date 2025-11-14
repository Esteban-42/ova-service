package co.edu.uceva.ovaservice.model;

public class Ova {

    private Long id;
    private String nombre;
    private String descripcion;
    private Long cursoId;

    public Ova(Long id, String nombre, String descripcion, Long cursoId) {
        this.id = id;
        this.nombre = nombre;
        this.descripcion = descripcion;
        this.cursoId = cursoId;
    }

    public Long getId() { return id; }
    public String getNombre() { return nombre; }
    public String getDescripcion() { return descripcion; }
    public Long getCursoId() { return cursoId; }
}
