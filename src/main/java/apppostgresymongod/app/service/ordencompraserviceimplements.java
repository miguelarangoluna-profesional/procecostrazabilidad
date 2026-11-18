package apppostgresymongod.app.service;

import apppostgresymongod.app.dao.ordencompraDAO;
import apppostgresymongod.app.domain.ordencompra;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class ordencompraserviceimplements implements ordencompraservice{

    @Autowired
    private ordencompraDAO ocdao;
    
    @Override
    @Transactional(readOnly = true)
    public List<ordencompra> listarordencompra() {
        return (List<ordencompra>) ocdao.findAll();
    }

    @Override
    @Transactional()
    public void guardarordencompra(ordencompra oc) {
        ocdao.save(oc);
    }

    @Override
    @Transactional()
    public void eliminarordencompra(ordencompra oc) {
        ocdao.delete(oc);
    }

    @Override
    @Transactional(readOnly = true)
    public ordencompra buscarordencompra(ordencompra oc) {
        return ocdao.findById(oc.getCodigoordencompra()).orElse(null);
    }
    
}
