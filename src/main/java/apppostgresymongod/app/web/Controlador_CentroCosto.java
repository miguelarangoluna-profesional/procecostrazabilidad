/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package apppostgresymongod.app.web;

import apppostgresymongod.app.domain.centrocosto;
import apppostgresymongod.app.service.centrocostoservice;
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
import org.springframework.web.bind.annotation.RestController;

/**
 *
 * @author USUARIO
 */
@Controller
@Slf4j
public class Controlador_CentroCosto {
    
    @Autowired
    private centrocostoservice ccservice;
    
    @GetMapping("/listarcentrocosto")
    public ResponseEntity listarcentrocosto(Model modelo){
        var lista = ccservice.listarcentrocosto();
        return ResponseEntity.ok("listar centro de costo: "+lista);
    }
    
    @PostMapping("/guardarcentrocosto")
    public String guardarcentrocosto(@Valid @ModelAttribute ("centrocosto") centrocosto cc, BindingResult error){
        if(error.hasErrors()){
           return "centrocosto/formulariocentrocosto";
        }
        ccservice.guardarcentrocosto(cc);
        log.info("Guardado el centro de costo: {}",cc);
        return "redirect:/";
    }
    
    @GetMapping("/eliminarcentrocosto")
    public String deletecentrocosto(centrocosto cc){
        ccservice.eliminarcentrocosto(cc);
        return "forward:/listadecentrocosto";
    }
            
}
