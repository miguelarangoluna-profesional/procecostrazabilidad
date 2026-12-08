/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package apppostgresymongod.app.dao;

import apppostgresymongod.app.domain.trazabilidad;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.transaction.annotation.Transactional;

/**
 *
 * @author USUARIO
 */
public interface trazabilidadDAO extends JpaRepository<trazabilidad, Integer>{
    
    public List<trazabilidad> findByProgramaasignado_Servicio_Codigoservicio(Integer codigo);
    
    Long countBy();
    
    @Transactional
    @Modifying(clearAutomatically = true)
    @Query("delete from trazabilidad t where t.codigotrazabilidad =:codigo")
    void eliminaregistro(@Param("codigo") int codigo);
    
}
