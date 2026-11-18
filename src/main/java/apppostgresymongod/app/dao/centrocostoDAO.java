package apppostgresymongod.app.dao;

import apppostgresymongod.app.domain.centrocosto;
import org.springframework.data.jpa.repository.JpaRepository;

public interface centrocostoDAO extends JpaRepository<centrocosto, Integer> {
    
}
