package apppostgresymongod.app.Security;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.authorization.method.AuthorizeReturnObject;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
@EnableWebSecurity
public class securityconfig {

    private final UserDetailsService userdetailservice;

    private final PasswordEncoder passwordenconder;
    
    @Autowired
    private gestorautenticacionexitosaautentincacion gestionautenticacion;
    
    @Autowired
    public securityconfig(UserDetailsService userdetailservice, PasswordEncoder passwordenconder) {
        this.userdetailservice = userdetailservice;
        this.passwordenconder = passwordenconder;
    }

    @Bean
    public SecurityFilterChain securityfiltechain(HttpSecurity http) throws Exception {
            http.
                    csrf(csrf -> csrf.disable()).
                    authorizeHttpRequests(autorizacion -> autorizacion.
                    requestMatchers("/login","/resources/**","/estilos/**").permitAll().
                    requestMatchers("/listaservicio").hasRole("ingenieroproyecto").
                    requestMatchers("/listadeempleados","/listadeprogramacion").hasAnyRole("supervisor","superadmin").
                    requestMatchers("/listatrazabilidad").hasRole("liderdeproyectos").
                    requestMatchers("/listadecentrocosto").hasRole("comercial").
                    requestMatchers("/").hasRole("superadmin").
                    anyRequest().authenticated()).
                    formLogin(logi -> logi.
                            loginPage("/login").
                            successHandler(gestionautenticacion).
                            permitAll()).
                    logout(salida -> salida.
                            logoutUrl("/logout")).
                    exceptionHandling(excepsion -> excepsion.
                            accessDeniedPage("/errores/403"));
            return http.build();
    }
}
