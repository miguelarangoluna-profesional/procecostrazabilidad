/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package apppostgresymongod.app.service;

import apppostgresymongod.app.domain.detallefactura;
import java.util.List;

/**
 *
 * @author USUARIO
 */
public interface detallefacturaservice {
   public List<detallefactura> listadetallefactura();
   
   public void guardardetallefactura(detallefactura df);
   
   public void eliminadetallefactura(detallefactura df);
   
   public detallefactura buscardetallefactura(detallefactura df);
   
}
