package apppostgresymongod.app.web;

import apppostgresymongod.app.domain.producto;
import apppostgresymongod.app.service.productoservice;
import java.time.LocalDate;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.servlet.ModelAndView;

/**
 *
 * @author USUARIO
 */
@RestController
@Slf4j
public class controladorproducto  {
    
    @Autowired
    private productoservice pservice;
    
    @PostMapping("/guardarproducto11")
    public ModelAndView guardarproducto11(producto p){
        log.info("el producto a guardar es: "+p);
        p.setFechacreacion(LocalDate.now());
        p.setFechaupdate(LocalDate.now());
        pservice.guardarproducto(p);
        log.info("producto guardado exitosamente {}",p);
        return new ModelAndView("forward:/listatest");
    }
    
    @GetMapping("/agregarproductotest11")
    public ModelAndView agregarproducto11(@ModelAttribute ("producto") producto p){
        return new ModelAndView("test/formulariotest");
    }
            
}
