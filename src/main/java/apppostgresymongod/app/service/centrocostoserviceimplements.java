package apppostgresymongod.app.service;

import apppostgresymongod.app.dao.centrocostoDAO;
import apppostgresymongod.app.domain.centrocosto;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class centrocostoserviceimplements implements centrocostoservice{

    @Autowired
    private centrocostoDAO cdao;
    
    @Override
    @Transactional(readOnly = true)
    public List<centrocosto> listarcentrocosto() {
        return (List<centrocosto>) cdao.findAll();
    }

    @Override
    @Transactional()
    public void guardarcentrocosto(centrocosto cc) {
        cdao.save(cc);
    }

    @Override
    @Transactional()
    public void eliminarcentrocosto(centrocosto cc) {
        cdao.delete(cc);
    }

    @Override
    @Transactional(readOnly = true)
    public centrocosto buscarcentrocosto(centrocosto cc) {
        return cdao.findById(cc.getCodigocentrocosto()).orElse(null);
    }
    
}