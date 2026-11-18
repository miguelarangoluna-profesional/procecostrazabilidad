/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package apppostgresymongod.app.service;

import apppostgresymongod.app.domain.tipousuario;
import java.util.List;

/**
 *
 * @author USUARIO
 */
public interface tipousuarioservice {
    public List<tipousuario> listatipousuario();
    
    public void guardartipousuario(tipousuario tu);
    
    public void eliminartipousuario(tipousuario tu);
    
    public tipousuario buscartipousuario(tipousuario tu);
}
