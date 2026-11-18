/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package apppostgresymongod.app.procesos;

/**
 *
 * @author USUARIO
 */
public enum procesointerno {
    SINASIGNAR("SIN ASIGNAR PROCESO"),
    ASIGNADO("RESPONSABLE ASIGNADO"),
    EJECUTADO("PROYECTO O SERVICIO EN EJECUCION"),
    SEGUIMIENTO("ESTADO DEL PROYECTO Y/O SERVICIO"),
    COMPLETADO("PROYECTO y/O SERVICIO TERMINADO");
    
    public final String proceso;
    
    procesointerno(String proceso){
        this.proceso= proceso;
    }

    public String getProceso() {
        return proceso;
    }
    
    
    
}
