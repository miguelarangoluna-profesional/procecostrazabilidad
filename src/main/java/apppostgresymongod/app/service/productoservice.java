/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package apppostgresymongod.app.service;

import apppostgresymongod.app.domain.producto;
import java.util.List;

/**
 *
 * @author USUARIO
 */
public interface productoservice {
    public List<producto> listarproducto();
    
    public void guardarproducto(producto p);
    
    public void eliminarproducto(producto p);
    
    public producto buscarproducto(producto p);
}
