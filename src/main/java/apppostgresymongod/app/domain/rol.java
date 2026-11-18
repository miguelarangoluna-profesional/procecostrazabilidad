package apppostgresymongod.app.domain;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotEmpty;
import java.io.Serializable;
import java.util.List;
import lombok.*;

@Entity
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@ToString(onlyExplicitlyIncluded = true)
@Table(name = "rol")
public class rol implements Serializable{
    private static final long SerialversionUID = 1L;
    
    @Id
    @Column(name = "codigorol")
    @GeneratedValue(strategy = GenerationType.SEQUENCE)
    private Integer codigorol;
    
    @ToString.Include
    @NotEmpty(message = "Debe digitar nombre para este campo")
    private String nombre;
    
    @ToString.Include
    @NotEmpty(message = "Debe digitar cargo para este campo")
    private String cargo;
    
    @ToString.Include
    @NotEmpty(message = "Debe digitar codigo para este campo")
    private String codigo;
    
    @OneToMany(mappedBy = "rol",fetch = FetchType.EAGER,cascade = {CascadeType.MERGE,CascadeType.PERSIST},orphanRemoval = true)
    private List<usuario> listarol;
}
