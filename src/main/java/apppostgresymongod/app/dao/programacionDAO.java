package apppostgresymongod.app.dao;

import apppostgresymongod.app.domain.programacionevento;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;

public interface programacionDAO extends JpaRepository<programacionevento, Integer>{
    
    public List<programacionevento> findByServicio_Codigoservicio(Integer codigo);
    
    Long countBy();
    
    public programacionevento findByCodigoprogramacion(int codigo);
    
}
