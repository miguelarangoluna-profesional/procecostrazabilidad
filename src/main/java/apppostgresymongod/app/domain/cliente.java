package apppostgresymongod.app.domain;

import jakarta.persistence.*;
import java.io.Serializable;
import java.util.List;
import lombok.*;

@Entity
@Getter
@Setter
@ToString(onlyExplicitlyIncluded = true)
@Table(name = "cliente")
@AllArgsConstructor
@NoArgsConstructor
public class cliente implements Serializable{
    public static final long SerialVersionUID = 1L;
    
    @Id
    @Column(name = "codigocliente")
    @GeneratedValue(strategy = GenerationType.SEQUENCE)
    private Integer codigocliente;
    
    @ToString.Include
    private String nit;
    
    @ToString.Include
    private String razonsocial;
    
    @ToString.Include
    private String direccion;
    
    @ToString.Include
    private String contacto;
    
    @ToString.Include
    private String celular;
    
    @OneToMany(mappedBy = "cliente",cascade = {CascadeType.MERGE,CascadeType.PERSIST},fetch = FetchType.EAGER,orphanRemoval = true)
    private List<ordencompra> listaordencompra;
    
}
