/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package apppostgresymongod.app.web;

import apppostgresymongod.app.domain.cliente;
import apppostgresymongod.app.domain.servicio;
import apppostgresymongod.app.domain.tipousuario;
import apppostgresymongod.app.service.clienteservice;
import apppostgresymongod.app.service.ordencompraservice;
import apppostgresymongod.app.service.servicioservice;
import apppostgresymongod.app.service.tipousuarioservice;
import jakarta.validation.Valid;
import lombok.Getter;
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



@Controller
@Slf4j
public class Controlador_navegacion {
    
    @Autowired
    private clienteservice clservice;
    
    @Autowired
    private servicioservice sservice;
    
    @Autowired
    private ordencompraservice ocservice;
    
    @Autowired
    private tipousuarioservice tuservice;
    
    @GetMapping("/ventanaregistrocliente")
    public String registrarcliente(@ModelAttribute ("cliente")cliente c){
        return "cliente/formulariocliente";
    }
    
    @GetMapping("/listadodeservicio")
    public String listadodeservicio(Model modelo){
        modelo.addAttribute("listaservicio", sservice.listarservicio());
        return "servicio/listaservicio";
    }
    
    @GetMapping("/listadeordenesdecompra")
    public String listaordencompra(Model modelo){
        modelo.addAttribute("listaordencompra", ocservice.listarordencompra());
        return "ordencompra/listarordencompra";
    }
    
    @PostMapping("/guardarcliente")
    public String guardarcliente(@Valid @ModelAttribute ("cliente") cliente c,BindingResult errores){
        if(errores.hasErrors()){
            System.out.println("Debes registrar el campo vacio");
        }
        clservice.guardarcliente(c);
        return "forward:/listarcliente";
    }
    
    @PostMapping("/guardarservicio")
    public String guardarservicio(@Valid @ModelAttribute ("servicio")servicio s,
            BindingResult errores,
            @RequestParam("codigocc") int codigocentrocosto,
            @RequestParam("codigooc") int codigoordencompra){
        if(errores.hasErrors()){
            System.out.println("Debe registrar los campos vacios");
        }
        sservice.guardarservicionccoc(s, codigocentrocosto, codigoordencompra);
        return "redirect:/listadodeservicio";
    }
    
    
    @GetMapping("/listatiposdeusuario")
    public String listartiposdeusuario(Model modelo){
        modelo.addAttribute("listatipousuario", tuservice.listatipousuario());
        return "tipousuario/listatipousuario";
    }
    
    @PostMapping("/guardartipousuario")
    public String guardartipodeusuario(@Valid @ModelAttribute ("tipousuario")tipousuario tu, BindingResult errores){
        if(errores.hasErrors()){
            return "tipousuario/formulariotipousuario";
        }
        tuservice.guardartipousuario(tu);
        return "redirect:/listatiposdeusuario";
    }
    
    
    
    

}
