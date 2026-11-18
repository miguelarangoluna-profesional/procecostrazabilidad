package apppostgresymongod.app.service;

import apppostgresymongod.app.domain.rol;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import apppostgresymongod.app.dao.rolDAO;
import org.springframework.transaction.annotation.Transactional;

@Service
public class rolserviceimplements implements rolservice {

    
    @Autowired
    private rolDAO rdao;
    
    @Override
    @Transactional(readOnly = true)
    public List<rol> listaroles() {
        return (List<rol>) rdao.findAll();
    }

    @Override
    @Transactional()
    public void guardaroles(rol r) {
        rdao.save(r);
    }

    @Override
    @Transactional()
    public void eliminaroles(rol r) {
        rdao.delete(r);
    }

    @Override
    @Transactional(readOnly = true)
    public rol buscarrol(rol r) {
        return rdao.findById(r.getCodigorol()).orElse(null);
    }
    
}
