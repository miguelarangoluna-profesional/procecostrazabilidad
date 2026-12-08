package apppostgresymongod.app.web;

import apppostgresymongod.app.domain.programacionevento;
import apppostgresymongod.app.procesos.areasinternas;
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
import org.springframework.web.servlet.ModelAndView;

@Controller
@Slf4j
public class Controlador_Programacion {

    @Autowired
    private programacioneventoservice pgservice;

    @Autowired
    private trazabilidadservice trservice;

    @GetMapping("/listarprogramacion")
    public ModelAndView listarprogramacion(Model modelo) {
//        var lista = pgservice.listarprogramacion();
        return new ModelAndView("redirect:/listaprogramacionempleado");
    }
    
    @GetMapping("/listadeprogramaciongeneral")
    public String listaprogram(Model modelo){
        modelo.addAttribute("listaprogramacion", pgservice.listarprogramacion());
        return "programacion/listarprogramacion";
    }

    @GetMapping("/listaprogramacionempleado")
    public String listatareasempleado(Model modelo) {
        modelo.addAttribute("listaprogramacion", pgservice.listarprogramacion());
        return "programacion/listarprogramacion";
    }

    @PostMapping("/guardarprogramacion")
    public String guardarprogramacion(@Valid @ModelAttribute("programacionevento") programacionevento pe,
            BindingResult errores,
            @RequestParam("codeempleado") String codestringempleado,
            @RequestParam("codeservicio") int codeservicio) {
        if (errores.hasErrors()) {
            return "programacion/formularioprogramacion";
        }
        if ("No asignado".equals(codestringempleado)) {
            System.out.println("no tiene asignado un empleado");
            pgservice.guardarprogramacionservicio(pe, codeservicio);
            return "redirect:/listadeprogramacion";
        } else {
            int codeempleado = Integer.parseInt(codestringempleado);
            pgservice.guardarprogramacionempleadoservicio(pe, codeempleado, codeservicio);
        }

        return "redirect:/listadeprogramacion";
    }

    @GetMapping("/eliminarprogramacion/{codigoprogramacion}")
    public String eliminarprogramacion(programacionevento pe) {
        System.out.println("programacion es: " + pe);
//        pe = pgservice.buscarprogramacion(pe);
//        log.info("los datos de la programacion son: {} ",pe);
        pgservice.eliminarprogramacion(pe);
        System.out.println("eliminar programacion");
        return "redirect:/listadeprogramacion";
    }

    @GetMapping("/editarprogramacion")
    public String editarprogramacion() {
        System.out.println("editar programacion");
        return "redirect:/";
    }
    
    

}
