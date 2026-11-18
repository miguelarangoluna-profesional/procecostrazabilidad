/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package apppostgresymongod.app.especiales;

import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

/**
 *
 * @author USUARIO
 */
@Component
public class FuncionesEspeciales {
    
    public String encriptadordeclaves(String clave){
        PasswordEncoder encoder = new BCryptPasswordEncoder();
        String generador = encoder.encode(clave);
        return generador;
    }
    
}
