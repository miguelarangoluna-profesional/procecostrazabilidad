package apppostgresymongod.app.service;

import apppostgresymongod.app.dao.productoDAO;
import apppostgresymongod.app.domain.producto;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class productoserviceimplements implements productoservice{

    @Autowired
    private productoDAO pdao;
    
    @Override
    @Transactional(readOnly = true)
    public List<producto> listarproducto() {
        return (List<producto>) pdao.findAll();
    }

    @Override
    @Transactional()
    public void guardarproducto(producto p) {
        pdao.save(p);
    }

    @Override
    @Transactional()
    public void eliminarproducto(producto p) {
        pdao.delete(p);
    }

    @Override
    @Transactional(readOnly = true)
    public producto buscarproducto(producto p) {
        return pdao.findById(p.getCodigoproducto()).orElse(null);
    }
    
}
