package apppostgresymongod.app.domain;

import jakarta.persistence.*;
import java.io.Serializable;
import java.time.LocalDate;
import java.util.List;
import lombok.*;

@Entity
@Getter
@Setter
@ToString(onlyExplicitlyIncluded = true)
@EqualsAndHashCode(onlyExplicitlyIncluded = true)
@Table(name = "programacion")
@NoArgsConstructor
@AllArgsConstructor
public class programacionevento implements Serializable{
    private static final long SerialversionUID = 1L;
    
    @Id
    @Column(name = "codigoprogramacion")
    @GeneratedValue(strategy = GenerationType.SEQUENCE)
    @EqualsAndHashCode.Include
    private Integer codigoprogramacion;
    
    @ToString.Include
    private LocalDate fechaasignada;
    
    @ToString.Include
    private LocalDate fechaactualizada;
    
    @ToString.Include
    @Column(name = "estadoasignacion", nullable = false, columnDefinition = "varchar(50) default 'sin asignar tareas'")
    private String estadoasignacion ="sin asignar tareas";
    
    @ManyToOne()
    @JoinColumn(name = "cod_servicio",referencedColumnName = "codigoservicio")
    @ToString.Include
    private servicio servicio;
    
    @ManyToOne()
    @JoinColumn(name = "cod_empleado",referencedColumnName = "codigoempleado")
    @ToString.Include
    private empleado empleado;
    
    @OneToMany(mappedBy = "programaasignado",fetch = FetchType.EAGER,cascade = {CascadeType.REMOVE,CascadeType.PERSIST},orphanRemoval = true)
    List<trazabilidad> listatrazabilidad;
}
