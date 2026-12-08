package apppostgresymongod.app.domain;

import jakarta.persistence.*;
import java.io.Serializable;
import java.time.LocalDate;
import lombok.*;
import org.springframework.format.annotation.DateTimeFormat;

@Entity
@Getter
@Setter
@ToString(onlyExplicitlyIncluded = true)
@EqualsAndHashCode(onlyExplicitlyIncluded = true)
@Table(name = "trazabilidad")
@AllArgsConstructor
@NoArgsConstructor
public class trazabilidad implements Serializable{
    private static final long serialversionUID = 1L;
    
    @Id
    @Column(name = "codigotrazabilidad")
    @GeneratedValue(strategy = GenerationType.SEQUENCE)
    @ToString.Include
    @EqualsAndHashCode.Include
    private Integer codigotrazabilidad;
    
    @ToString.Include
    @DateTimeFormat(pattern = "yyyy-MM-dd")
    private LocalDate fechaprogramacioninicio;
    
    @ToString.Include
    @DateTimeFormat(pattern = "yyyy-MM-dd")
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