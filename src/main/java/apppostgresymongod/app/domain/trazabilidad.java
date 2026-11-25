package apppostgresymongod.app.domain;

import jakarta.persistence.*;
import java.io.Serializable;
import java.time.LocalDate;
import lombok.*;

@Entity
@Getter
@Setter
@ToString(onlyExplicitlyIncluded = true)
@Table(name = "trazabilidad")
@AllArgsConstructor
@NoArgsConstructor
public class trazabilidad implements Serializable{
    private static final long serialversionUID = 1L;
    
    @Id
    @Column(name = "codigotrazabilidad")
    @GeneratedValue(strategy = GenerationType.SEQUENCE)
    private Integer codigotrazabilidad;
    
    @ToString.Include
    private LocalDate fechaprogramacioninicio;
    
    @ToString.Include
    private LocalDate fechaprogramacionfin;
    
    @ToString.Include
    private String estado;
    
    @ToString.Include
    private String descripciontarea;
    
    
    @ToString.Include
    @ManyToOne()
    @JoinColumn(name = "cod_programacion",referencedColumnName = "codigoprogramacion")
    private programacionevento programaasignado;
}