/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package apppostgresymongod.app.service;

import apppostgresymongod.app.domain.empleado;
import java.util.List;

/**
 *
 * @author USUARIO
 */
public interface empleadoservice {
    public List<empleado> listarempleado();
    
    public void guardarempleado(empleado e);
    
    public void eliminarempleado(empleado e);
    
    public empleado buscarempleado(empleado e);
}
