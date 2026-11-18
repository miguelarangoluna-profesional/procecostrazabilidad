package apppostgresymongod.app.domain;

import jakarta.persistence.*;
import java.io.Serializable;
import java.time.LocalDate;
import lombok.*;
import org.springframework.format.annotation.DateTimeFormat;

@Entity
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@ToString(onlyExplicitlyIncluded = true)
@Table(name = "usuario")
public class usuario implements Serializable{
    private static final long SerialversionUID=1L;
    
    
    @ToString.Include
    @Id
    @Column(name = "codigousuario")
    @GeneratedValue(strategy = GenerationType.SEQUENCE)
    private Integer codigousuario;
    
    @ToString.Include
    @DateTimeFormat(pattern = "yyyy-MM-dd")
    private LocalDate fechacreacion;
    
    @ToString.Include
    @DateTimeFormat(pattern = "yyyy-MM-dd")
    private LocalDate fechaupdate;
    
    @ToString.Include
    private boolean is_active;
    
    @ToString.Include
    private String nombre;
    
    @ToString.Include
    private String clave;
    
    @ManyToOne(fetch = FetchType.EAGER,optional = true)
    @JoinColumn(name = "cod_rol",referencedColumnName = "codigorol")
    @ToString.Include
    private rol rol;
    
    @ManyToOne(fetch = FetchType.EAGER,optional = true)
    @JoinColumn(name = "cod_tipousuario",referencedColumnName = "codigotipousuario")
    @ToString.Include
    private tipousuario tipousuario;
    
    @ManyToOne(fetch = FetchType.EAGER,optional = true)
    @JoinColumn(name = "cod_empleado",referencedColumnName = "codigoempleado")
    @ToString.Include
    private empleado empleado;
}
