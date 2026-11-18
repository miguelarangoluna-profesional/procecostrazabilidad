package apppostgresymongod.app.web;

import apppostgresymongod.app.domain.rol;
import apppostgresymongod.app.service.rolservice;
import jakarta.validation.Valid;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.servlet.ModelAndView;

@RestController
@Slf4j
public class Controlador_Rol {
    
    @Autowired
    private rolservice rservice;
    
    @GetMapping("/listaroles")
    public ModelAndView listaroles(Model modelo){
        modelo.addAttribute("listaroles", rservice.listaroles());
        return new ModelAndView("rol/listaroles");
    }
    
    @GetMapping("/listaderoles")
    public ResponseEntity listaderoles(Model modelo){
        var lista = rservice.listaroles();
        modelo.addAttribute("listaroles", lista);
        return ResponseEntity.ok("lista de roles");
    }
    
    @PostMapping("/guardar_roles")
    public ResponseEntity guardaroles(@Valid @ModelAttribute("rol") rol r, BindingResult errores){
        if(errores.hasErrors()){
           return ResponseEntity.ok("No debe haber campos vacios para este formulario");
        }
        System.out.println("rol "+r);
        String anticiparnombre = "ROLE_";
        r.setCargo(anticiparnombre+r.getCargo());
        System.out.println("el nombre es: "+r.getCargo());
        rservice.guardaroles(r);
        return ResponseEntity.ok("Rol guardado exitosamente "+r);
    }
    
    @GetMapping("/agregar_rol")
    public ModelAndView agregarrol(rol r){
        return new ModelAndView("rol/formulariorol");
    }
            
}