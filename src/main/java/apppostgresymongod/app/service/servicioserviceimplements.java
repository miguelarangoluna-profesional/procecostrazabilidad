package apppostgresymongod.app.service;

import apppostgresymongod.app.dao.servicioDAO;
import apppostgresymongod.app.domain.centrocosto;
import apppostgresymongod.app.domain.ordencompra;
import apppostgresymongod.app.domain.servicio;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class servicioserviceimplements implements servicioservice{

    @Autowired
    private servicioDAO sdao;
    
    @Autowired
    private centrocostoservice ccservice;
    
    @Autowired
    private ordencompraservice ocservice;
    
    @Override
    @Transactional(readOnly = true)
    public List<servicio> listarservicio() {
        return (List<servicio>) sdao.findAll();
    }

    @Override
    @Transactional()
    public void guardarservicio(servicio s) {
        sdao.save(s);
    }

    @Override
    @Transactional()
    public void eliminarservicio(servicio s) {
        sdao.delete(s);
    }

    @Override
    @Transactional(readOnly = true)
    public servicio buscarservicio(servicio s) {
        return sdao.findById(s.getCodigoservicio()).orElse(null);
    }

    @Override
    @Transactional()
    public void guardarservicionccoc(servicio s, int codigocentrocosto, int codigoordencompra) {
        centrocosto cc = new centrocosto();
        ordencompra oc = new ordencompra();
        cc.setCodigocentrocosto(codigocentrocosto);
        oc.setCodigoordencompra(codigoordencompra);
        cc = ccservice.buscarcentrocosto(cc);
        oc = ocservice.buscarordencompra(oc);
        s.setCentrocosto(cc);
        s.setOrdencompra(oc);
        guardarservicio(s);
    }
    
}
