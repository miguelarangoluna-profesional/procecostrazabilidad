package apppostgresymongod.app.web;

import apppostgresymongod.app.domain.usuario;
import apppostgresymongod.app.service.empleadoservice;
import apppostgresymongod.app.service.rolservice;
import apppostgresymongod.app.service.tipousuarioservice;
import apppostgresymongod.app.service.usuarioservice;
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
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.servlet.ModelAndView;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
@Slf4j
public class Controlador_Usuario {

    @Autowired
    private usuarioservice uservice;

    @Autowired
    private rolservice rservice;
    
    @Autowired
    private empleadoservice empservice;

    @Autowired
    private tipousuarioservice tuservice;

    @GetMapping("/listarusuario")
    public String listadeusuario(Model modelo) {
        var lista = uservice.listarusuario();
        modelo.addAttribute("listausuario", uservice.listarusuario());
        return "usuario/listausuario";
    }

    @GetMapping("/agregarusuario")
    public String agregarusuario(Model modelo) {
        var lista = tuservice.listatipousuario();
        
        modelo.addAttribute("usuario", new usuario());
        modelo.addAttribute("listatipousuario", tuservice.listatipousuario());
        modelo.addAttribute("listarol", rservice.listaroles());
        modelo.addAttribute("listaempleado", empservice.listarempleado());
        return "usuario/formulariousuario";
    }

    @PostMapping("/guardarusuario")
    public String guardarusuario(@Valid @ModelAttribute("usuario") usuario u,
            BindingResult errores,
            @RequestParam("codetipousuario") int codtipousuario,
            @RequestParam("coderol") int codrol,
            @RequestParam("codeempleado") int codigoempleado){
        if (errores.hasErrors()) {
            System.out.println("Debe diligenciar el campo");
        }
        System.out.println("codigo tipousuario: " + codtipousuario + " " + "codigo rol: " + codrol);
        System.out.println("usuario: " + u);
        uservice.guardarusuariotipoandrol(u, codtipousuario, codrol,codigoempleado);
        return "redirect:/listarusuario";
    }

//    @GetMapping("/eliminarusuario/{codigousuario}")
//    public String deleteusuario(@PathVariable("codigousuario") Integer codigousuario,@RequestParam ("codigousuario")int codigo) {
    @GetMapping("/eliminarusuario")
    public String deleteusuario(@RequestParam("codigousuario") Integer codigo, usuario us) {
//        usuario u = new usuario();
//        u.setCodigousuario(codigo);
        uservice.eliminarusuario(us);
        uservice.eliminarusuario(us);
//        uservice.eliminarusuarioPorId(codigo);
        return "redirect:/listarusuario";
    }

    @GetMapping("/editarusuario1")
    public String editusuario1(@RequestParam("codigousuario") Integer codigousuario, Model modelo) {
        usuario us = new usuario();
        us.setCodigousuario(codigousuario);
        // 1. Buscamos el usuario por su ID
//        usuario u = uservice.buscarusuario(codigousuario);
        usuario u = uservice.buscarusuario(us);
        if (u == null) {
            return "redirect:/listarusuario";
        }
        // 2. Agregamos los datos al modelo
        modelo.addAttribute("usuario", u);
        modelo.addAttribute("listatipousuario", tuservice.listatipousuario());
        modelo.addAttribute("listarol", rservice.listaroles());
        modelo.addAttribute("estado", "Editado el formulario: ");
//        modelo.addAttribute("nombrerol", u.getRol().getNombre());
//        modelo.addAttribute("nombretipousuario", u.getTipousuario().getNombre());
        // 3. Imprime solo datos primitivos si deseas hacer debugging
        log.info("Cargando usuario con ID: {}", u.getCodigousuario());
        return "usuario/formulariousuario";
    }

    @GetMapping("/editarusuario")
    public String editusuario(@RequestParam("codigousuario") Integer codigousuario,
            Model modelo,
            RedirectAttributes redirecciona) {
        usuario u = new usuario();
        u.setCodigousuario(codigousuario);
        usuario user = uservice.buscarusuario(u);
//        if(user ==null){
//            return "redirect:/listarusuario";
//        }
//        System.out.println("usuario con buscar: " + user);
        modelo.addAttribute("usuario", user);
        modelo.addAttribute("listatipousuario", tuservice.listatipousuario());
        modelo.addAttribute("listarol", rservice.listaroles());
        modelo.addAttribute("estado", "Editado el formulario: ");
        modelo.addAttribute("nombrerol", user.getRol().getNombre());
        modelo.addAttribute("nombretipousuario", user.getTipousuario().getNombre());
        log.info("Los datos del usuario buscado son: {}", u);
        return "usuario/formulariousuario";
    }
}
