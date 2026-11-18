/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package apppostgresymongod.app.domain;

import jakarta.persistence.*;
import java.io.Serializable;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import lombok.*;
import org.hibernate.annotations.JdbcTypeCode;
import org.hibernate.type.SqlTypes;

/**
 *
 * @author USUARIO
 */
@Entity
@Getter
@Setter
@ToString(onlyExplicitlyIncluded = true)
@Table(name = "producto")
@AllArgsConstructor
@NoArgsConstructor
public class producto implements Serializable {

    private static final long SerialVersionUID = 1L;

    @Id
    @Column(name = "codigoproducto")
    @GeneratedValue(strategy = GenerationType.SEQUENCE)
    @ToString.Include
    private Integer codigoproducto;

    @ToString.Include
    private String nombre;

    @ToString.Include
    private BigDecimal cantidad;

    @ToString.Include
    private LocalDate fechacreacion;

    @ToString.Include
    private LocalDate fechaupdate;

    @ToString.Include
    @JdbcTypeCode(SqlTypes.JSON)
    @Column(name = "adicionales", nullable = false)
    private List<adicional> adicionales = new ArrayList<>();

}
