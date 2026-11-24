/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package apppostgresymongod.app.web;

import apppostgresymongod.app.domain.programacionevento;
import apppostgresymongod.app.procesos.areasinternas;
import apppostgresymongod.app.service.programacioneventoservice;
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
import org.springframework.web.servlet.ModelAndView;

/**
 *
 * @author USUARIO
 */
@Controller
@Slf4j
public class Controlador_Programacion {
    
    @Autowired
    private programacioneventoservice pgservice;
    
    
    
    @GetMapping("/listarprogramacion")
    public ModelAndView listarprogramacion (Model modelo){
        var lista = pgservice.listarprogramacion();
        return new ModelAndView("redirect:/listaprogramacionempleado");
    }
    
    @GetMapping("/listaprogramacionempleado")
    public String listatareasempleado(Model modelo){
        modelo.addAttribute("listaprogramacion", pgservice.listarprogramacion());
        return "programacion/listarprogramacion";
    }
    
    @PostMapping("/guardarprogramacion")
    public String guardarprogramacion(@Valid @ModelAttribute("programacionevento") programacionevento pe,
            BindingResult errores,
            @RequestParam("codeempleado") int codeempleado,
            @RequestParam("codeservicio") int codeservicio){
        if(errores.hasErrors()){
            return "programacion/formularioprogramacion";
        }
        pgservice.guardarprogramacionempleadoservicio(pe, codeempleado, codeservicio);
        return "redirect:/listadeprogramacion";
    }
    
    
    @GetMapping("/eliminarprogramacion/{codigoprogramacion}")
    public String eliminarprogramacion(programacionevento pe){
        System.out.println("programacion es: "+pe);
//        pe = pgservice.buscarprogramacion(pe);
//        log.info("los datos de la programacion son: {} ",pe);
        pgservice.eliminarprogramacion(pe);
        System.out.println("eliminar programacion");
        return "redirect:/listarprogramacion";
    }
    
    @GetMapping("/editarprogramacion")
    public String editarprogramacion(){
        System.out.println("editar programacion");
        return "redirect:/";
    }
    
    @GetMapping("/listartrazabilidadporservicio/{codigo}")
    public String consultaestadoprogramacion(@PathVariable("codigo")int codigo,Model modelo){
        System.out.println("El codigodel servicio es: "+codigo);
        List<programacionevento> lista = new ArrayList<>();
        lista = pgservice.consultaestadoservicio(codigo);
        String estado=null;
        for(programacionevento pe : lista){
            System.out.println("descripo servicio: "+pe.getServicio());
            estado=pe.getServicio().getEstado();
        }
        if("SINASIGNAR".equals(estado)){
            System.out.println("estado: "+estado);
            System.out.println("No hay tareas");
        }else{
            System.out.println(estado);
        }
        lista.forEach(System.out::println);
        modelo.addAttribute("lista de servicio", lista);
        modelo.addAttribute("listatrazabilidad", lista);
        return "trazabilidad/listatrazabilidad";
    }
}
