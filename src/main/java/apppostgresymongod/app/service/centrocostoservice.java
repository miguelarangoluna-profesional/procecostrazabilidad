package apppostgresymongod.app.service;

import apppostgresymongod.app.domain.centrocosto;
import java.util.List;



public interface centrocostoservice {
    public List<centrocosto> listarcentrocosto ();
    
    public void guardarcentrocosto (centrocosto cc);
    
    public void eliminarcentrocosto (centrocosto cc);
    
    public centrocosto buscarcentrocosto (centrocosto cc);
    
}
