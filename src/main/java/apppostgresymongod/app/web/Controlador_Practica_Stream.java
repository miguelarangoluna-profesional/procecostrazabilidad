/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package apppostgresymongod.app.web;

import apppostgresymongod.app.domain.detallefactura;
import apppostgresymongod.app.domain.producto;
import apppostgresymongod.app.service.detallefacturaservice;
import apppostgresymongod.app.service.productoservice;
import java.util.List;
import java.util.stream.Collectors;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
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
public class Controlador_Practica_Stream {

    @Autowired
    private detallefacturaservice dfservice;

    @Autowired
    private productoservice pservice;

    @PostMapping("/practicaStream")
    public ResponseEntity practica(@ModelAttribute("detallefactura") detallefactura df) {
        dfservice.guardardetallefactura(df);
        log.info("Se ha guardado el siguiente detalle de la factura: {}", df);
        return ResponseEntity.ok("ok");
    }

    @GetMapping("/practicarcondetalleproducto")
    public ResponseEntity consulta() {
        System.out.println("estas en esta consulta");
        var lista = dfservice.listadetallefactura();
        var listaproducto = pservice.listarproducto();
        lista.forEach(System.out::println);
//        List<detallefactura> detail = lista.stream().
//                filter(p -> p.getDescripcion().equals("gabinete electrico")).
//                collect(Collectors.toList());
        List<detallefactura> detail = lista.stream().
                filter(p -> p.getPreciototal() >= 500000 && p.getPreciototal() <= 655000).
                collect(Collectors.toList());

        System.out.println("*************");
        detail.forEach(System.out::println);
        System.out.println("*********");
        List<String> listobjeto = lista.stream().
                map(df -> (df.getPreciototal() >= 500000 && df.getPreciototal() <= 651000) ? "tiene" : "no tiene").
                collect(Collectors.toList());
        listobjeto.forEach(System.out::println);
        System.out.println("/////////");
        String concepto ="Microcontrolador ATmega328P";
      
//        List<producto> detalleproducto = listaproducto.stream().
//                filter(a -> a.getNombre().equals("Integrados")).
//                collect(Collectors.toList());
        List<producto> detalleproducto = listaproducto.stream().
                filter(a -> a.getAdicionales() != null && !a.getAdicionales().isEmpty()).
                filter(a -> a.getAdicionales().stream().
//                        anyMatch(adi -> adi.concepto() != null && adi.concepto().equals(concepto))).
                        anyMatch(adi -> adi.concepto() != null && concepto.equalsIgnoreCase(adi.concepto()))).
                collect(Collectors.toList());
        System.out.println("resultado aqui");
        detalleproducto.forEach(System.out::println);
        System.out.println("///////////");

        List<String> estadolista = lista.stream().
                map(a -> {
                    String esta;
                    esta = a.getEstado();
                    if (esta.equals("activo")) {
                        esta = "contiene";
                    }
                    return esta;
                }).collect(Collectors.toList());
        estadolista.forEach(System.out::println);
        return ResponseEntity.ok("resultado");
    }
    
    @GetMapping("/testconsulta")
    public ResponseEntity consultastest(@RequestParam ("dato")String dato){
        log.info("Hola Miguel Arcadio Arango Luna");
        System.out.println("dato:  "+dato);
        String mensaje = "Hola Ingeniero Miguel Arango Luna";
        return ResponseEntity.ok("Ok "+mensaje);
    }

}
