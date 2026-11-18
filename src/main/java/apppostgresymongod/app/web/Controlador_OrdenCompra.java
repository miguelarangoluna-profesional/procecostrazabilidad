/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package apppostgresymongod.app.web;

import apppostgresymongod.app.domain.cliente;
import apppostgresymongod.app.domain.ordencompra;
import apppostgresymongod.app.service.clienteservice;
import apppostgresymongod.app.service.ordencompraservice;
import jakarta.validation.Valid;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

/**
 *
 * @author USUARIO
 */
@RestController
@Slf4j
public class Controlador_OrdenCompra {
    
    @Autowired
    private ordencompraservice ocservice;
    
    @Autowired
    private clienteservice clservice;
    
    @GetMapping("/listarordencompra")
    public ResponseEntity listarordencompra(Model modelo){
        var lista = ocservice.listarordencompra();
        return ResponseEntity.ok("lista de ordenes de compra: "+lista);
    }
    
    @PostMapping("/guardarordencompra")
    public String guardarordencompra(@Valid @ModelAttribute("ordencompra") ordencompra oc,
            BindingResult errores,
            @RequestParam ("codigocliente") int codigo){
        if(errores.hasErrors()){
            System.out.println("Debe diligenciar los campos vacios");
        }
        System.out.println("el codigo del cliente es: "+codigo);
        cliente c = new cliente();
        c.setCodigocliente(codigo);
        c = clservice.buscacliente(c);
        log.info("El cliente buscado es: {}",c);
        oc.setCliente(c);
        ocservice.guardarordencompra(oc);
        return "guardada la orden de compra";
    }
    
}
