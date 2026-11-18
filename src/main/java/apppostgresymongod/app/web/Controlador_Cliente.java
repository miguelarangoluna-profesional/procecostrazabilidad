/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package apppostgresymongod.app.web;

import apppostgresymongod.app.domain.cliente;
import apppostgresymongod.app.service.clienteservice;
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

/**
 *
 * @author USUARIO
 */
@RestController
@Slf4j
public class Controlador_Cliente {
    
    @Autowired
    private clienteservice clservice;
    
    @GetMapping("/listarcliente")
    public ResponseEntity listarcliente(Model modelo){
        var lista = clservice.listarcliente();
        return ResponseEntity.ok("Listado de cliente: "+lista);
    }
    
    @PostMapping("/guardarcliente1")
    public String guardarcliente1(@Valid @ModelAttribute ("cliente") cliente c,BindingResult errores){
        if(errores.hasErrors()){
            System.out.println("Debes registrar el campo vacio");
        }
        clservice.guardarcliente(c);
        return "guardado exitosamente el cliente";
    }
}
