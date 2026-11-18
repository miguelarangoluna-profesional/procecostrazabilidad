package apppostgresymongod.app.Security;

import apppostgresymongod.app.dao.usuarioDAO;
import apppostgresymongod.app.domain.rol;
import apppostgresymongod.app.domain.usuario;
import java.util.ArrayList;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

/**
 *
 * @author USUARIO
 */
@Service
public class usuarioconfiguracion implements UserDetailsService{

    @Autowired
    private usuarioDAO udao;
    
    @Bean
    public PasswordEncoder passwordencocer(){
        return new BCryptPasswordEncoder();
    }
    
    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        usuario u = udao.findByNombre(username);
        System.out.println("nombre buscado "+u);
        if(u ==null){
            throw new UsernameNotFoundException("usuario no encontrado");
        }
        var rol= new ArrayList<GrantedAuthority>();
        for(usuario roles : u.getRol().getListarol()){
            System.out.println("El cargo es: "+u.getRol().getCargo());
            rol.add(new SimpleGrantedAuthority(roles.getRol().getCargo()));
        }
        return new User(u.getNombre(),u.getClave(),rol);
    }   
}