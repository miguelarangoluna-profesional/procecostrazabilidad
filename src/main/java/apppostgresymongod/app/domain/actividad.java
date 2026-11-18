package apppostgresymongod.app.domain;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Getter
@Setter
@Table(name = "actividad")
@ToString(onlyExplicitlyIncluded = true)
@AllArgsConstructor
@NoArgsConstructor
public class actividad {
    private static final long SerialversionUID= 1L;
    
    @Id
    @Column(name = "codigoactividad")
    @GeneratedValue(strategy = GenerationType.SEQUENCE)
    private Integer codigoactividad;
    
//    @ManyToOne
//    @JoinColumn(name = "cod_cliente",referencedColumnName = "codigocliente")
//    private cliente cliente;
    
//    @ManyToOne
//    @JoinColumn(name = "cod_centrocosto",referencedColumnName = "codigocentrocosto")
//    private centrocosto centrocosto;
    
    
}
