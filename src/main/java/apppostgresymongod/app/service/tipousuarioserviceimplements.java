/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package apppostgresymongod.app.service;

import apppostgresymongod.app.dao.tipousuarioDAO;
import apppostgresymongod.app.domain.tipousuario;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 *
 * @author USUARIO
 */
@Service
public class tipousuarioserviceimplements implements tipousuarioservice{

    @Autowired
    private tipousuarioDAO tudao;
    
    @Override
    @Transactional(readOnly = true)
    public List<tipousuario> listatipousuario() {
        return (List<tipousuario>) tudao.findAll();
    }

    @Override
    @Transactional()
    public void guardartipousuario(tipousuario tu) {
        tudao.save(tu);
    }

    @Override
    @Transactional()
    public void eliminartipousuario(tipousuario tu) {
        tudao.delete(tu);
    }

    @Override
    @Transactional(readOnly = true)
    public tipousuario buscartipousuario(tipousuario tu) {
        return tudao.findById(tu.getCodigotipousuario()).orElse(null);
    }
    
}
