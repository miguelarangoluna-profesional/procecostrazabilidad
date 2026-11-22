package apppostgresymongod.app.domain;

import java.util.ArrayList;
import java.util.List;



public class tareasasignadas {
    
    private List<trazabilidad> tareas= new ArrayList<>();

    public List<trazabilidad> getTareas() {
        return tareas;
    }
    
    public void agregarTarea(trazabilidad tr){
        this.tareas.add(tr);
    }
    
    public void limpiartareas(){
        tareas.clear();
    }
    
    public boolean isEmpty(){
        return tareas.isEmpty();
    }
    
    public void eliminarselecciontarea(int posicion){
        tareas.remove(posicion);
    }
    
    public void editartareas(int posicion,trazabilidad tr){
        tareas.set(posicion, tr);
    }
}
