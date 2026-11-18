package apppostgresymongod.app.web;

import apppostgresymongod.app.domain.empleado;
import apppostgresymongod.app.service.empleadoservice;
import jakarta.validation.Valid;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.servlet.ModelAndView;

//@RestController
@Controller
@Slf4j
public class Controlador_Empleado {
    
    @Autowired
    private empleadoservice eservice;
    
    @GetMapping("/listarempleado")
    public ResponseEntity listarempleado(Model modelo){
        var lista = eservice.listarempleado();
        return ResponseEntity.ok("lista de empleados: {}"+lista);
    }
    
    @PostMapping("/guardarempleado")
    public ModelAndView guardarempleado(@Valid @ModelAttribute("empleado") empleado e,BindingResult errores){
        if(errores.hasErrors()){
            return new ModelAndView("empleado/formularioempleado");
        }
        eservice.guardarempleado(e);
        return new ModelAndView("redirect:/listadeempleados");
    }
    
    @GetMapping("/editarempleado")
    public ModelAndView editempleado(empleado e,Model modelo){
        log.info("el empleado: {}",e.getCodigoempleado());
        e = eservice.buscarempleado(e);
        System.out.println("el empleado buscado es: "+e);
        modelo.addAttribute("empleado", e);
        return new ModelAndView("empleado/formularioempleado");
    }
    
    @GetMapping("/eliminarempleado/{codigoempleado}")
    public ModelAndView redireccionar(empleado e){
        System.out.println("el empleado a eliminar es: "+e.getCodigoempleado());
//        e = eservice.buscarempleado(e);
        eservice.eliminarempleado(e);
        return new ModelAndView("forward:/listadeempleados");
    }
    
}
