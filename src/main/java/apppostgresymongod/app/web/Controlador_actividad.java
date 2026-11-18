/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package apppostgresymongod.app.web;

import apppostgresymongod.app.domain.cliente;
import apppostgresymongod.app.domain.servicio;
import apppostgresymongod.app.service.clienteservice;
import apppostgresymongod.app.service.servicioservice;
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

/**
 *
 * @author USUARIO
 */
@Controller
@Slf4j
public class Controlador_actividad {
    
    @Autowired
    private clienteservice cservice;
    
    @Autowired
    private servicioservice sservice;
    
    
    @GetMapping("/listacliente1")
    public ResponseEntity listarcliente(){
        var listacliente = cservice.listarcliente();
        
        return ResponseEntity.ok("Listado de clientes");
    }
    
    @PostMapping("/guardarclienteactividad")
    public String guardarcliente(cliente c){
        cservice.guardarcliente(c);
        return "redirect:/listadodeservicio";
    }
    
    @PostMapping("/guardarservicio1")
    public String guardarservicio(@Valid @ModelAttribute ("servicio")servicio s,
            BindingResult errores,
            @RequestParam("codigocc") int codigocentrocosto,
            @RequestParam("codigooc") int codigoordencompra){
        if(errores.hasErrors()){
            System.out.println("Debe registrar los campos vacios");
        }
        sservice.guardarservicionccoc(s, codigocentrocosto, codigoordencompra);
        return "redirect:/";
    }
    
    @GetMapping("/listadoclientes")
    public String listadoclietes(Model modelo){
        modelo.addAttribute("listacliente", cservice.listarcliente());
        return "cliente/listacliente";
    }

    
    @GetMapping("/listadodeservicio1")
    public String listadodeservicio(Model modelo){
        modelo.addAttribute("listacliente", cservice.listarcliente());
        return "cliente/listacliente";
    }
}
