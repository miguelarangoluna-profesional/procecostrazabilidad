/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package apppostgresymongod.app.service;

import apppostgresymongod.app.domain.ordencompra;
import java.util.List;

/**
 *
 * @author USUARIO
 */
public interface ordencompraservice {
    public List<ordencompra> listarordencompra();
    
    public void guardarordencompra (ordencompra oc);
    
    public void eliminarordencompra (ordencompra oc);
    
    public ordencompra buscarordencompra (ordencompra oc);
}
