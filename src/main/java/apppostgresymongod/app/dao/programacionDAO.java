package apppostgresymongod.app.dao;

import apppostgresymongod.app.domain.programacionevento;
import org.springframework.data.jpa.repository.JpaRepository;

public interface programacionDAO extends JpaRepository<programacionevento, Integer>{
    
}
