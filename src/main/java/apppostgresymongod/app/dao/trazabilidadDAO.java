/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package apppostgresymongod.app.dao;

import apppostgresymongod.app.domain.trazabilidad;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;

/**
 *
 * @author USUARIO
 */
public interface trazabilidadDAO extends JpaRepository<trazabilidad, Integer>{
    
    public List<trazabilidad> findByProgramaasignado_Servicio_Codigoservicio(Integer codigo);
    
    Long countBy();
    
}
