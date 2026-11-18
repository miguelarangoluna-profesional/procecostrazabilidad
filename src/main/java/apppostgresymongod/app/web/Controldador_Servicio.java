package apppostgresymongod.app.web;

import apppostgresymongod.app.domain.servicio;
import apppostgresymongod.app.procesos.areasinternas;
import apppostgresymongod.app.service.centrocostoservice;
import apppostgresymongod.app.service.ordencompraservice;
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
import org.springframework.web.bind.annotation.RestController;

@RestController
//@Controller
@Slf4j
public class Controldador_Servicio {
    
    @Autowired
    private servicioservice sservice;
    
    @Autowired
    private ordencompraservice ocservice;
    
    @Autowired
    private centrocostoservice ccservice;
    
    @GetMapping("/listarservicio")
    public ResponseEntity listarservicio(Model modelo){
        var lista = sservice.listarservicio();
        return ResponseEntity.ok(lista);
    }
    
    
    @PostMapping("/guardarserviciorest")
    public String guardarserviciorest(@Valid @ModelAttribute ("servicio")servicio s,
            BindingResult errores,
            @RequestParam("codigocc") int codigocentrocosto,
            @RequestParam("codigooc") int codigoordencompra){
        if(errores.hasErrors()){
            System.out.println("Debe registrar los campos vacios");
        }
        sservice.guardarservicionccoc(s, codigocentrocosto, codigoordencompra);
        return "guardado el servicio";
    }
    
    
}
