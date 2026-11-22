package apppostgresymongod.app.web;

import apppostgresymongod.app.domain.programacionevento;
import apppostgresymongod.app.domain.tareasasignadas;
import apppostgresymongod.app.domain.trazabilidad;
import apppostgresymongod.app.service.programacioneventoservice;
import apppostgresymongod.app.service.trazabilidadservice;
import jakarta.validation.Valid;
import java.util.ArrayList;
import java.util.List;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.SessionAttributes;
import org.springframework.web.bind.support.SessionStatus;

@Controller
@Slf4j
@SessionAttributes({"asignaciontareas","carritotareas"})
public class Controlador_Trazabilidad {
    
    @Autowired
    private trazabilidadservice trservice;
    
    @Autowired
    private programacioneventoservice prservice;
    
    @ModelAttribute("asignaciontareas")
    private List<trazabilidad> tareas(){
        return new ArrayList<>();
    }
    
    @ModelAttribute("carritotareas")
    private tareasasignadas carritotareas(){
        return new tareasasignadas();
    }
    
    @GetMapping("/listartrazabilidadtest")
    public ResponseEntity listartrazabilidadtes(Model modelo){
        var lista = trservice.listartrazabilidad();
        return ResponseEntity.ok("listado de trazabilidad "+lista);
    }
    
    @GetMapping("/listartrazabilidad")
    public String listartrazabilidad(Model modelo){
        var lista = trservice.listartrazabilidad();
        modelo.addAttribute("listatrazabilidad", trservice.listartrazabilidad());
        return "trazabilidad/listatrazabilidad";
    }
    
    @PostMapping("guardartrazabilidad")
    public String guardartrazabilidad(@Valid @ModelAttribute("trazabilidad") trazabilidad tr, 
            BindingResult errores,
            @RequestParam("codeprograma") int codeprograma){
        if(errores.hasErrors()){
            return "trazabilidad/formulariotrazabilidad";
        }
        System.out.println("trababilidad es: "+tr);
        log.info("trazabilidad {}",tr);
        trservice.guardartrabalidadprogramacion(tr, codeprograma);
        return "redirect:/listartrazabilidad";
    }
    
    @GetMapping("/eliminartrazabilidad/{codigotrazabilidad}")
    public String deletetrazabilidad(trazabilidad tr){
        trservice.eliminartrazabilidad(tr);
        return "redirect:/listartrazabilidad";
    }
    
    @GetMapping("/pruebaprocesotest")
    public String pruebaproceso(){
        return "redirect:/";
    }
    
    @GetMapping("/agregartrazabilidadprogramacion/{codigoprogramacion}/{codigotrazabilidad}")
    public String agregartrazabilidadprogramacion(@PathVariable ("codigoprogramacion")int codeprogra,
            @PathVariable("codigotrazabilidad")int codetraza,
            Model modelo,
            @ModelAttribute("asignaciontareas") List<trazabilidad> actividad){
        System.out.println("el codigo de programacion es: "+codeprogra);
        System.out.println("el codigo de trazabilidad es: "+codetraza);
        programacionevento pe = new programacionevento();
        trazabilidad tr = new trazabilidad();
        tr.setCodigotrazabilidad(codetraza);
        tr = trservice.buscartrazabilidad(tr);
        pe.setCodigoprogramacion(codeprogra);
        pe = prservice.buscarprogramacion(pe);
        log.info("programacion {}",pe);
        log.info("trazabilida {}",tr);
        actividad.add(tr);
        log.info("tareas vacias {}",actividad);
        modelo.addAttribute("trazabilidad",new trazabilidad());
        modelo.addAttribute("listadetareas",actividad);
        return "trazabilidad/formulariotrazabilidadyprogramacion";
    }
    
    @GetMapping("/agregartarea")
    public String agregartarea(@ModelAttribute ("asignaciontareas") List<trazabilidad> actividad,
            @ModelAttribute("trazabilidad") trazabilidad tr,
            Model modelo){
        actividad.add(tr);
        System.out.println(actividad.size());
        modelo.addAttribute("listadetareas", actividad);
        modelo.addAttribute("trazabilidad", new trazabilidad());
        log.info("tarea {}",actividad);
        return "trazabilidad/formulariotrazabilidadyprogramacion";
    }
    
    @GetMapping("/eliminartarea/{eliminar}")
    public String eliminarseleccion(
            @ModelAttribute("asignaciontareas") List<trazabilidad> asignaciontareas,
            @PathVariable("eliminar")int posicion,
            Model modelo){
        System.out.println("posicion: "+posicion);
        System.out.println("tamaño de la lista es: "+asignaciontareas.size());
        log.info("listado de tareas: {}",asignaciontareas);
        asignaciontareas.remove(posicion);
        modelo.addAttribute("trazabilidad", new trazabilidad());
        return "redirect:/";
    }
    
    @GetMapping("/limpiar")
    public String limpiarcarrito(
            @ModelAttribute("asignaciontareas") List<trazabilidad> tareas,
            Model modelo,
            trazabilidad tr){
        tareas.clear();
        modelo.addAttribute("listadetareas", tareas);
        return "trazabilidad/formulariotrazabilidadyprogramacion";
    }
    
    @GetMapping("/limpiarstatus")
    public String limpiadogeneral(SessionStatus status){
        status.setComplete();
        return "redirect:/";
    }
    
    @GetMapping("/editartarea")
    public String editartarea(@RequestParam("posicion") int posicion,
            @ModelAttribute("asignaciontareas")List<trazabilidad> tarea,
            Model modelo){
        log.info("La posicion es: {}",posicion);
        log.info("la tarea es: {}",tarea.get(posicion));
        trazabilidad tr = new trazabilidad();
        tr.setDescripciontarea(tarea.get(posicion).getDescripciontarea());
        tr.setEstado(tarea.get(posicion).getEstado());
        tr.setFechaprogramacioninicio(tarea.get(posicion).getFechaprogramacioninicio());
        tr.setFechaprogramacionfin(tarea.get(posicion).getFechaprogramacionfin());
        
        modelo.addAttribute("listadetareas", tarea);
        modelo.addAttribute("trazabilidad", tr);
        return "trazabilidad/formulariotrazabilidadyprogramacion";
    }
}