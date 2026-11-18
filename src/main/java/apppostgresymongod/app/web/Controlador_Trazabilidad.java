package apppostgresymongod.app.web;

import apppostgresymongod.app.domain.trazabilidad;
import apppostgresymongod.app.service.trazabilidadservice;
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

@Controller
@Slf4j
public class Controlador_Trazabilidad {
    
    @Autowired
    private trazabilidadservice trservice;
    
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
}