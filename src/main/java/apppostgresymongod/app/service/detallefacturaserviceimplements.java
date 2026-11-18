package apppostgresymongod.app.service;

import apppostgresymongod.app.dao.detallefacturaDAO;
import apppostgresymongod.app.domain.detallefactura;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class detallefacturaserviceimplements implements detallefacturaservice{

    @Autowired
    private detallefacturaDAO dfdao;
    
    @Override
    @Transactional(readOnly = true)
    public List<detallefactura> listadetallefactura() {
        return dfdao.findAll();
    }

    @Override
    @Transactional()
    public void guardardetallefactura(detallefactura df) {
        dfdao.save(df);
    }

    @Override
    @Transactional()
    public void eliminadetallefactura(detallefactura df) {
        dfdao.delete(df);
    }

    @Override
    @Transactional(readOnly = true)
    public detallefactura buscardetallefactura(detallefactura df) {
        return dfdao.findById(df.getCodigodetallefactura()).orElse(null);
    }
    
}
