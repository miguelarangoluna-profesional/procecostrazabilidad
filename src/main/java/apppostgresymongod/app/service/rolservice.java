/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package apppostgresymongod.app.service;

import apppostgresymongod.app.domain.rol;
import java.util.List;

/**
 *
 * @author USUARIO
 */
public interface rolservice {
    public List<rol> listaroles();
    
    public void guardaroles(rol r);
    
    public void eliminaroles(rol r);
    
    public rol buscarrol (rol r);
}
