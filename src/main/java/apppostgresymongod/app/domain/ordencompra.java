package apppostgresymongod.app.domain;

import jakarta.persistence.*;
import java.io.Serializable;
import java.time.LocalDate;
import lombok.*;

@Entity
@Getter
@Setter
@ToString(onlyExplicitlyIncluded = true)
@Table(name = "ordencompra")
@AllArgsConstructor
@NoArgsConstructor
public class ordencompra implements Serializable{
    private static final long SerialversionUID = 1L;
    
    @Id
    @Column(name = "codigoordencompra")
    @GeneratedValue(strategy = GenerationType.SEQUENCE)
    private Integer codigoordencompra;
    
    private LocalDate fechacreacion;
    
    private LocalDate fechaupdate;
    
    private String numeroorden;
    
    private String montototal;
    
    @ManyToOne()
    @JoinColumn(name = "cod_cliente",referencedColumnName = "codigocliente")
    private cliente cliente;
    
    
}
