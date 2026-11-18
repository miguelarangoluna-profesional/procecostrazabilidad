package apppostgresymongod.app.web;

import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@Slf4j
public class Controlador_Compra {
    
    @GetMapping("/carritocompra")
    public ResponseEntity carrito(@RequestParam("dato")String dato){
        System.out.println("dato recibido "+dato);
        return ResponseEntity.ok("registro exitoso");
    }
    
}
