package apppostgresymongod.app.Security;

import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.Set;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.authority.AuthorityUtils;
import org.springframework.security.web.authentication.AuthenticationSuccessHandler;
import org.springframework.stereotype.Component;

@Component
public class gestorautenticacionexitosaautentincacion implements AuthenticationSuccessHandler {

    @Override
    public void onAuthenticationSuccess(HttpServletRequest request, HttpServletResponse response, 
            Authentication authentication) 
            throws IOException, ServletException {
        Set<String> roles = AuthorityUtils.authorityListToSet(authentication.getAuthorities());
        String contexpath = request.getContextPath();
        if (roles.contains("ROLE_ingenieroproyecto")) {
            response.sendRedirect(contexpath + "/listaservicio");
        } else if (roles.contains("ROLE_supervisor")) {
            response.sendRedirect(contexpath + "/listadeempleados");
        } else if (roles.contains("ROLE_liderdeproyectos")) {
            response.sendRedirect(contexpath + "/listaroles");
        } else if(roles.contains("ROLE_comercial")) {
            response.sendRedirect(contexpath+"/listadecentrocosto");
        }else if(roles.contains("ROLE_superadmin")){
            response.sendRedirect(contexpath + "/");
        }else{
            response.sendRedirect(contexpath + "/errores/403");
        }
    }

}