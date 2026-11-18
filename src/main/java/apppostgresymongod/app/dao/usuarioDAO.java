package apppostgresymongod.app.dao;

import apppostgresymongod.app.domain.usuario;
import org.springframework.data.jpa.repository.JpaRepository;



public interface usuarioDAO extends JpaRepository<usuario,Integer>{
    public usuario findByNombre(String nombre);
}
