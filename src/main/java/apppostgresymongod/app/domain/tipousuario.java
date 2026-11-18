package apppostgresymongod.app.domain;

import jakarta.persistence.*;
import java.io.Serializable;
import java.util.List;
import lombok.*;


@Entity
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@ToString(onlyExplicitlyIncluded = true)
@Table(name = "tipousuario")
public class tipousuario implements Serializable {
    private static final long SerialversionUID = 1L;
    
    @Id
    @Column(name = "codigotipousuario")
    @GeneratedValue(strategy = GenerationType.SEQUENCE)
    private Integer codigotipousuario;
    
    @ToString.Include
    private String nombre;
    
    @ToString.Include
    private boolean is_active;
    
    @ToString.Include
    private String codigo;
    
    @OneToMany(mappedBy = "tipousuario",fetch = FetchType.EAGER,cascade = {CascadeType.MERGE,CascadeType.PERSIST},orphanRemoval = true)
    private List<usuario> listatipousuario;
    
    
}
