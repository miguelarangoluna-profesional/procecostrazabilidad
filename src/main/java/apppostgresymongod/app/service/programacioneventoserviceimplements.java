/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package apppostgresymongod.app.service;

import apppostgresymongod.app.dao.programacionDAO;
import apppostgresymongod.app.domain.empleado;
import apppostgresymongod.app.domain.programacionevento;
import apppostgresymongod.app.domain.servicio;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 *
 * @author USUARIO
 */
@Service
public class programacioneventoserviceimplements implements programacioneventoservice{

    @Autowired
    private programacionDAO pgdao;
    
    @Autowired
    private servicioservice sservice;
    
    @Autowired
    private empleadoservice eservice;
    
    @Override
    @Transactional(readOnly = true)
    public List<programacionevento> listarprogramacion() {
        return (List<programacionevento>) pgdao.findAll();
    }

    @Override
    @Transactional()
    public void guardarprogramacion(programacionevento pe) {
        pgdao.save(pe);
    }

    @Override
    @Transactional()
    public void eliminarprogramacion(programacionevento pe) {
        pgdao.delete(pe);
    }

    @Override
    @Transactional(readOnly = true)
    public programacionevento buscarprogramacion(programacionevento pe) {
        return pgdao.findById(pe.getCodigoprogramacion()).orElse(null);
    }

    @Override
    public void guardarprogramacionempleadoservicio(programacionevento pe, int codeoempleado, int codeservicio) {
        servicio s = new servicio();
        empleado e = new empleado();
        s.setCodigoservicio(codeservicio);
        e.setCodigoempleado(codeoempleado);
        s = sservice.buscarservicio(s);
        e = eservice.buscarempleado(e);
        pe.setEstadoasignacion("asignado");
        pe.setServicio(s);
        pe.setEmpleado(e);
        guardarprogramacion(pe);
    }

    @Override
    public List<programacionevento> consultaestadoservicio(Integer codigo) {
        return pgdao.findByServicio_Codigoservicio(codigo);
    }

    @Override
    public Long contadorfilas() {
        return pgdao.countBy();
    }

    @Override
    public void guardarprogramacionservicio(programacionevento pe, int codeservicio) {
        servicio s = new servicio();
        s.setCodigoservicio(codeservicio);
        s = sservice.buscarservicio(s);
        
        pe.setServicio(s);
        guardarprogramacion(pe);
    }

    @Override
    public programacionevento buscarprogramacionporcodigo(int codigoprogramacion) {
        return pgdao.findByCodigoprogramacion(codigoprogramacion);
    }
    
}
