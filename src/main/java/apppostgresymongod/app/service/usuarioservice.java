/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package apppostgresymongod.app.service;

import apppostgresymongod.app.domain.usuario;
import java.util.List;

/**
 *
 * @author USUARIO
 */
public interface usuarioservice {
    public List<usuario> listarusuario();
    
    public void guardarusuario (usuario u);
    
    public void eliminarusuario (usuario u);
    
    public void eliminarusuarioPorId(int codigo);
    
    public void eliminarusuariocompleto(usuario u);
    
    public usuario buscarusuario(usuario u);
    
    public usuario buscarpornombre(String nombre);
    
    public void guardarusuariotipoandrol(usuario u,int codetipousuario,int coderol, int codeempleado);
}
