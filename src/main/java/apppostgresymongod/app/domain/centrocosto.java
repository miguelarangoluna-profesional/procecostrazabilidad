/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package apppostgresymongod.app.domain;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Null;
import java.io.Serializable;
import java.time.LocalDate;
import java.util.List;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

/**
 *
 * @author USUARIO
 */
@Entity
@Getter
@Setter
@ToString(onlyExplicitlyIncluded = true)
@Table(name = "centrocosto")
@NoArgsConstructor
@AllArgsConstructor
public class centrocosto implements Serializable{
    private static final long SerialversionUID = 1L;
    
    @Id
    @Column(name = "codigocentrocosto")
    @GeneratedValue(strategy = GenerationType.SEQUENCE)
    private Integer codigocentrocosto;
    
    
    @ToString.Include
    @NotEmpty(message = "Debes registrar la descripcion")
    private String descripcion;
    
    @ToString.Include
    @NotNull(message = "Debes registrar el campo fecha inicio")
    private LocalDate fechainicio;
    
    @ToString.Include
    @NotNull(message = "Debes registrar el campo fecha update")
    private LocalDate fechaupdate;
    
    @ToString.Include
    @NotNull(message = "Debes registrar el campo valor")
    private long valor;
    
}
