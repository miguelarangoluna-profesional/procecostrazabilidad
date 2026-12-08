 package apppostgresymongod.app.service;

import apppostgresymongod.app.domain.programacionevento;
import java.util.List;

public interface programacioneventoservice {
    public List<programacionevento> listarprogramacion();
    
    public void guardarprogramacion (programacionevento pe);
    
    public void eliminarprogramacion (programacionevento pe);
    
    public programacionevento buscarprogramacion (programacionevento pe);
    
    public programacionevento buscarprogramacionporcodigo(int codigoprogramacion);
    
    public void guardarprogramacionempleadoservicio(programacionevento pe, int codeoempleado,int codeservicio);

    public List<programacionevento> consultaestadoservicio(Integer codigo);
    
    public void guardarprogramacionservicio(programacionevento pe,int codeservicio);
    
    public Long contadorfilas();
}
