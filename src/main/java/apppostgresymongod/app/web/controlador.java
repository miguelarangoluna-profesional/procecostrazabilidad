package apppostgresymongod.app.web;

import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class controlador {

    @GetMapping("/")
    public String principal(Authentication user) {
        System.out.println("user " + user.getName());
        return "principal/index";
    }

    @GetMapping("/login")
    public String login() {
        System.out.println("ventana login");
        return "login";
    }

    @GetMapping("/controlingreso")
    public String reintertar() {
        return "redirect:/login";
    }

    @GetMapping("/errores/403")
    public String accesodenegado() {
        return "errores/403";
    }
    
    @GetMapping("/enviandoacontroladortest")
    public String mensaje(){
        return "redirect:/reportes";
    }

}
