/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package apppostgresymongod.app.especiales;

import apppostgresymongod.app.procesos.areasinternas;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.*;

/**
 *
 * @author USUARIO
 */
public class encriptador {
    
    public static void main(String[] args) {
        String encriptar = "1234";
        PasswordEncoder encoder = new BCryptPasswordEncoder();
        String clave = encoder.encode(encriptar);
        System.out.println(encriptar);
        System.out.println(clave);
//        for(areasinternas ai : areasinternas.values()){
//            System.out.println("areas: "+ai);
//        }
    }
}
