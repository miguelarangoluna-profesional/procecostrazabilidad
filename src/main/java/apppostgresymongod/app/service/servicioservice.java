/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package apppostgresymongod.app.service;

import apppostgresymongod.app.domain.servicio;
import java.util.List;

/**
 *
 * @author USUARIO
 */
public interface servicioservice {
    public List<servicio> listarservicio();
    
    public void guardarservicio (servicio s);
    
    public void eliminarservicio (servicio s);
    
    public servicio buscarservicio(servicio s);
    
    public void guardarservicionccoc(servicio s,int codigocentrocosto,int codigoordencompra);
}
