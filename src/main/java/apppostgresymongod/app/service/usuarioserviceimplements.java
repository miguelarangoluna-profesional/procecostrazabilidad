package apppostgresymongod.app.service;

import apppostgresymongod.app.dao.usuarioDAO;
import apppostgresymongod.app.domain.empleado;
import apppostgresymongod.app.domain.rol;
import apppostgresymongod.app.domain.tipousuario;
import apppostgresymongod.app.domain.usuario;
import apppostgresymongod.app.especiales.FuncionesEspeciales;
import java.time.LocalDate;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;



@Service
public class usuarioserviceimplements implements usuarioservice{

    @Autowired
    private usuarioDAO udao;
    
    @Autowired
    private FuncionesEspeciales fe;
    
    @Autowired
    private rolservice rservice;
    
    @Autowired
    private tipousuarioservice tuservice;
    
    @Autowired
    private empleadoservice empservice;
    
    @Override
    @Transactional(readOnly = true)
    public List<usuario> listarusuario() {
        return (List<usuario>) udao.findAll();
    }

    @Override
    @Transactional()
    public void guardarusuario(usuario u) {
        udao.save(u);
    }

    @Override
    @Transactional()
    public void eliminarusuario(usuario u) {
        udao.delete(u);
    }

    @Override
    @Transactional(readOnly = true)
    public usuario buscarusuario(usuario u) {
        return udao.findById(u.getCodigousuario()).orElse(null);
    }

    @Override
    public void guardarusuariotipoandrol(usuario u, int codetipousuario, int coderol,int codeempleado) {
        LocalDate fechacreacion = LocalDate.now();
        tipousuario tu = new tipousuario();
        rol ro = new rol();
        empleado em = new empleado();
        
        tu.setCodigotipousuario(codetipousuario);
        ro.setCodigorol(coderol);
        em.setCodigoempleado(codeempleado);
        tu = tuservice.buscartipousuario(tu);
        ro = rservice.buscarrol(ro);
        em = empservice.buscarempleado(em);
        System.out.println("la clave a encriptar es: "+u.getClave());
        String encriptarclave = fe.encriptadordeclaves(u.getClave());
        System.out.println("la clave encriptada es: "+encriptarclave);
        System.out.println("la fecha de creacion es: "+fechacreacion);
        u.setFechacreacion(fechacreacion);
        u.setFechaupdate(fechacreacion);
        u.setClave(encriptarclave);
        u.setRol(ro);
        u.setTipousuario(tu);
        u.setEmpleado(em);
        System.out.println("la informacion del usuario es: "+u);
        guardarusuario(u);
    }

    
    /*
     @Override
    @Transactional()
    public void eliminarusuarioPorId(int codigousuario) {
        if(udao.existsById(codigousuario)){
            udao.deleteById(codigousuario);
        }
    }
    */
    @Override
    @Transactional()
    public void eliminarusuarioPorId(int codigousuario) {
        usuario u = udao.findById(codigousuario).orElse(null);
        if(u !=null){
            u.setRol(null);
            u.setTipousuario(null);
            udao.saveAndFlush(u);
            udao.delete(u);
        }
    }
    
    @Override
    public void eliminarusuariocompleto(usuario u) {
        System.out.println("usuario: "+u);
        u = buscarusuario(u);
        int coderol= u.getRol().getCodigorol();
        int codetipousuario = u.getTipousuario().getCodigotipousuario();
        tipousuario tu = new tipousuario();
        rol ro = new rol();
        tu.setCodigotipousuario(codetipousuario);
        ro.setCodigorol(coderol);
        ro = rservice.buscarrol(ro);
        tu = tuservice.buscartipousuario(tu);
        System.out.println("tipousuario "+tu);
        System.out.println("rol: "+ro);
        u.setRol(ro);
        u.setTipousuario(tu);
        System.out.println("usuario completo: "+u);
        udao.delete(u);
//        udao.delete(u);
    }

    @Override
    public usuario buscarpornombre(String nombre) {
        return udao.findByNombre(nombre);
    }
    
}
