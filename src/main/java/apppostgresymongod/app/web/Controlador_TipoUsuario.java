/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package apppostgresymongod.app.web;

import apppostgresymongod.app.domain.tipousuario;
import apppostgresymongod.app.service.tipousuarioservice;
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

/**
 *
 * @author USUARIO
 */
@RestController
@Slf4j
public class Controlador_TipoUsuario {
    
    
    @Autowired
    private tipousuarioservice tuservice;
    
    @GetMapping("/listartipousuariorest")
    public ResponseEntity listartipousuariorest(Model modelo){
        var lista= tuservice.listatipousuario();
        modelo.addAttribute("listatipousuario", tuservice.listatipousuario());
        return ResponseEntity.ok("listar tipo de usuarios");
    }
    
    @PostMapping("/guardartipousuariorest")
    public ResponseEntity guardartipodeusuariorest(@Valid @ModelAttribute ("tipousuario")tipousuario tu, BindingResult errores){
        if(errores.hasErrors()){
            return ResponseEntity.ok("Debe registrar datos en este formulario");
        }
        tuservice.guardartipousuario(tu);
        return ResponseEntity.ok("Tipo de usuario guardado");
    }
    
    @GetMapping("/agregartipousuario")
    public ModelAndView agregartipousuario(@ModelAttribute("tipousuario") tipousuario tu){
        return new ModelAndView("tipousuario/formulariotipousuario");
    }
    
}