package co.edu.uceva.ovaservice.model;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "ovas")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Ova {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String titulo;
    private String descripcion;
    private String autor;
    private String url;
}
