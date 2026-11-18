package apppostgresymongod.app.procesos;



public enum areasinternas {
    SINASIGNAR(1,"SIN ASIGNAR PROCESO"),
    ASIGNADO(2,"RESPONSABLE ASIGNADO"),
    EJECUTADO(3,"PROYECTO O SERVICIO EN EJECUCION"),
    SEGUIMIENTO(4,"ESTADO DEL PROYECTO Y/O SERVICIO"),
    COMPLETADO(5,"PROYECTO y/O SERVICIO TERMINADO");
    
    private final String estado;
    
    private final int valor;
    
    areasinternas(int valor,String estado){
        this.estado=estado;
        this.valor=valor;
    }

    public String getEstado() {
        return estado;
    }

    public int getValor() {
        return valor;
    }

  
    
    
    
}
