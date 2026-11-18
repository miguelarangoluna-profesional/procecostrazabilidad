/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package apppostgresymongod.app.service;

import apppostgresymongod.app.domain.cliente;
import java.util.List;

/**
 *
 * @author USUARIO
 */
public interface clienteservice {
    public List<cliente> listarcliente();
    
    public void guardarcliente(cliente c);
    
    public void eliminarcliente(cliente c);
    
    public cliente buscacliente(cliente c);
}
