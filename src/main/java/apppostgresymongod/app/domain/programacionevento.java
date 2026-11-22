/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package apppostgresymongod.app.domain;

import jakarta.persistence.*;
import java.io.Serializable;
import java.time.LocalDate;
import java.util.List;
import lombok.*;

/**
 *
 * @author USUARIO
 */
@Entity
@Getter
@Setter
@ToString(onlyExplicitlyIncluded = true)
@Table(name = "programacion")
@NoArgsConstructor
@AllArgsConstructor
public class programacionevento implements Serializable{
    private static final long SerialversionUID = 1L;
    
    @Id
    @Column(name = "codigoprogramacion")
    @GeneratedValue(strategy = GenerationType.SEQUENCE)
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
    private servicio servicio;
    
    @ManyToOne()
    @JoinColumn(name = "cod_empleado",referencedColumnName = "codigoempleado")
    private empleado empleado;
    
    @OneToMany(mappedBy = "programaasignado",cascade = {CascadeType.REMOVE,CascadeType.PERSIST},orphanRemoval = true)
    List<trazabilidad> listatrazabilidad;
}
