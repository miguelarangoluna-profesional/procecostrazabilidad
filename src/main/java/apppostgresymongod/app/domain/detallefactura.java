package apppostgresymongod.app.domain;

import jakarta.persistence.*;
import java.io.Serializable;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;


@Entity
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@ToString(onlyExplicitlyIncluded = true)
@Table(name = "detallefactura")
public class detallefactura implements Serializable {
    private static final long SerialversionUID = 1L;

    @Id
    @Column(name = "codigodetallefactura")
    @GeneratedValue(strategy = GenerationType.SEQUENCE)
    private Integer codigodetallefactura;
    
    @ToString.Include
    private String estado;
    
    @ToString.Include
    private String descripcion;
    
    @ToString.Include
    private int cantidad;
    
    @ToString.Include
    private double preciototal;

//    public detallefactura() {
//    }
//
//    public detallefactura(String codigo, String estado, String descripcion, int cantidad, double precitotal) {
//        this.codigo = codigo;
//        this.estado = estado;
//        this.descripcion = descripcion;
//        this.cantidad = cantidad;
//        this.precitotal = precitotal;
//    }
//
//    public String getCodigo() {
//        return codigo;
//    }
//
//    public void setCodigo(String codigo) {
//        this.codigo = codigo;
//    }
//
//    public String getEstado() {
//        return estado;
//    }
//
//    public void setEstado(String estado) {
//        this.estado = estado;
//    }
//
//    public String getDescripcion() {
//        return descripcion;
//    }
//
//    public void setDescripcion(String descripcion) {
//        this.descripcion = descripcion;
//    }
//
//    public int getCantidad() {
//        return cantidad;
//    }
//
//    public void setCantidad(int cantidad) {
//        this.cantidad = cantidad;
//    }
//
//    public double getPrecitotal() {
//        return precitotal;
//    }
//
//    public void setPrecitotal(double precitotal) {
//        this.precitotal = precitotal;
//    }
//
//    @Override
//    public String toString() {
//        return "detallefactura{" + "codigo=" + codigo + ", estado=" + estado + ", descripcion=" + descripcion + ", cantidad=" + cantidad + ", precitotal=" + precitotal + '}';
//    }
//    
}
