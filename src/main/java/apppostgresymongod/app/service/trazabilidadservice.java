package apppostgresymongod.app.service;

import apppostgresymongod.app.domain.trazabilidad;
import java.util.List;

public interface trazabilidadservice {
    public List<trazabilidad> listartrazabilidad();
    
    public void guardartrazabilidad(trazabilidad t);
    
    public void guardartareas(List<trazabilidad> tareas,Integer codeprograma);
    
    public void eliminartrazabilidad(trazabilidad t);
    
    public void deletetrazabilidad(int codigo);
    
    public void borradodirecto(int codigo);
    
    public trazabilidad buscartrazabilidad(trazabilidad t);
    
    public void guardartrabalidadprogramacion(trazabilidad t, int codeprograma);
    
    public List<trazabilidad> consultatrazabilidaporservicio(Integer codigo);
    
    public Long contaractividades();
    
    
}
