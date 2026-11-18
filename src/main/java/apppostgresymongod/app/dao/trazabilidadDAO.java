/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package apppostgresymongod.app.dao;

import apppostgresymongod.app.domain.trazabilidad;
import org.springframework.data.jpa.repository.JpaRepository;

/**
 *
 * @author USUARIO
 */
public interface trazabilidadDAO extends JpaRepository<trazabilidad, Integer>{
    
}
