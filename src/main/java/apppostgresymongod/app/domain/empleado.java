/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package apppostgresymongod.app.domain;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotEmpty;
import java.io.Serializable;
import lombok.*;

/**
 *
 * @author USUARIO
 */
@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@ToString(onlyExplicitlyIncluded = true)
@Table(name = "empleado")
public class empleado implements Serializable {
    private static final long SerialVersionUID = 1L;
    
    @Id
    @Column(name = "codigoempleado")
    @GeneratedValue(strategy = GenerationType.SEQUENCE)
    private Integer codigoempleado;
    
    @ToString.Include
    private String nombres;
    
    @ToString.Include
    private String apellidos;
    
    @ToString.Include
    @NotEmpty(message = "Debe digitar este campo")
    private String correo;
    
    @ToString.Include
    @NotEmpty(message = "Debe digitar este campo")
    private String cargo;
    
    @ToString.Include
    @NotEmpty(message = "Debe digitar este campo")
    private String celular;
    
    @ToString.Include
    @NotEmpty(message = "Debe digitar este campo")
    private String salario;
    
    @ToString.Include
    @NotEmpty(message = "Debe digitar este campo")
    private String profesion;
    
    
    
    
    
  
}
