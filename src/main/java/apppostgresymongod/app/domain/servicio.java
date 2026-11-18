/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package apppostgresymongod.app.domain;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotEmpty;
import java.io.Serializable;
import java.time.LocalDate;
import lombok.*;

/**
 *
 * @author USUARIO
 */
@Entity
@Getter
@Setter
@ToString(onlyExplicitlyIncluded = true)
@AllArgsConstructor
@NoArgsConstructor
@Table(name = "servicio")
public class servicio implements Serializable{
    private static final long SerialversionUID = 1L;
    
    @Id
    @Column(name = "codigoservicio")
    @GeneratedValue(strategy = GenerationType.SEQUENCE)
    private Integer codigoservicio;
    
    @ToString.Include
    private LocalDate fechacreacion;
    
    @ToString.Include
    private LocalDate fechaactualizacion;
    
    @ToString.Include
    @NotEmpty(message = "no puede estar este campo vacio")
    private String descripcion;
    
    @ToString.Include
    @NotEmpty(message = "no puede estar este campo vacio")
    private String estado;
    
    @ManyToOne()
    @JoinColumn(name = "cod_centrocosto",referencedColumnName = "codigocentrocosto")
    private centrocosto centrocosto;
    
    @ManyToOne
    @JoinColumn(name = "cod_ordencompra",referencedColumnName = "codigoordencompra")
    private ordencompra ordencompra;
    
    
    
    
    
    
}
