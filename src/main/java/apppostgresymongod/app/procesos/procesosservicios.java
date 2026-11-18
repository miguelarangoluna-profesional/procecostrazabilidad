package apppostgresymongod.app.procesos;

public enum procesosservicios {
    
    ACTIVO("Activo"),
    INACTIVO("Inactivo"),
    PROCESO("Proceso"),
    TERMINADO("Terminado");
    
    public final String estado;
    
    procesosservicios(String condicion){
        this.estado = condicion;
    }

    public String getEstado() {
        return estado;
    }
    
    
    
    
}
