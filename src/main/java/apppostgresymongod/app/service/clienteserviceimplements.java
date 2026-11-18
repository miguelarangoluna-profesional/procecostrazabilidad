/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package apppostgresymongod.app.service;

import apppostgresymongod.app.dao.clienteDAO;
import apppostgresymongod.app.domain.cliente;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 *
 * @author USUARIO
 */
@Service
public class clienteserviceimplements implements clienteservice{

    
    @Autowired
    private clienteDAO cdao;
    
    @Override
    @Transactional(readOnly = true)
    public List<cliente> listarcliente() {
        return (List<cliente>) cdao.findAll();
    }

    @Override
    @Transactional
    public void guardarcliente(cliente c) {
        cdao.save(c);
    }

    @Override
    @Transactional
    public void eliminarcliente(cliente c) {
        cdao.delete(c);
    }

    @Override
    @Transactional
    public cliente buscacliente(cliente c) {
        return cdao.findById(c.getCodigocliente()).orElse(null);
    }
    
}
