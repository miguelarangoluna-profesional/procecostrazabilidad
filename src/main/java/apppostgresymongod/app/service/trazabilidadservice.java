/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package apppostgresymongod.app.service;

import apppostgresymongod.app.domain.trazabilidad;
import java.util.List;

/**
 *
 * @author USUARIO
 */
public interface trazabilidadservice {
    public List<trazabilidad> listartrazabilidad();
    
    public void guardartrazabilidad(trazabilidad t);
    
    public void eliminartrazabilidad(trazabilidad t);
    
    public trazabilidad buscartrazabilidad(trazabilidad t);
    
    public void guardartrabalidadprogramacion(trazabilidad t, int codeprograma);
}
