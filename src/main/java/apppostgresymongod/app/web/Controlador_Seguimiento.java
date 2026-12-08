package apppostgresymongod.app.web;

import apppostgresymongod.app.domain.centrocosto;
import apppostgresymongod.app.domain.cliente;
import apppostgresymongod.app.domain.empleado;
import apppostgresymongod.app.domain.ordencompra;
import apppostgresymongod.app.domain.programacionevento;
import apppostgresymongod.app.domain.servicio;
import apppostgresymongod.app.domain.trazabilidad;
import apppostgresymongod.app.procesos.areasinternas;
import apppostgresymongod.app.procesos.procesointerno;
import apppostgresymongod.app.service.centrocostoservice;
import apppostgresymongod.app.service.clienteservice;
import apppostgresymongod.app.service.empleadoservice;
import apppostgresymongod.app.service.ordencompraservice;
import apppostgresymongod.app.service.programacioneventoservice;
import apppostgresymongod.app.service.servicioservice;
import apppostgresymongod.app.service.trazabilidadservice;
import jakarta.validation.Valid;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
@Slf4j
public class Controlador_Seguimiento {

    @Autowired
    private servicioservice sservice;

    @Autowired
    private ordencompraservice ocservice;

    @Autowired
    private centrocostoservice ccservice;

    @Autowired
    private clienteservice clienteservice;

    @Autowired
    private empleadoservice eservice;

    @Autowired
    private programacioneventoservice peservice;

    @Autowired
    private trazabilidadservice tzservice;
    
    @GetMapping("/asignaractividad")
    public ResponseEntity listaractividad() {
        var lista = sservice.listarservicio();
        return ResponseEntity.ok("listar actividad: " + lista);
    }

    @GetMapping("/listaservicio")
    public String listaservicio(Model modelo) {
        var lista = sservice.listarservicio();
        modelo.addAttribute("listaservicio", lista);
        return "servicio/listaservicio";
    }

    @GetMapping("/agregarservicio")
    public String agregarservicio(Model modelo) {
        modelo.addAttribute("listaoc", ocservice.listarordencompra());
        modelo.addAttribute("listacc", ccservice.listarcentrocosto());
        modelo.addAttribute("listaestados", areasinternas.values());
        modelo.addAttribute("servicio", new servicio());
        return "servicio/formularioservicio";
    }

    @GetMapping("/adicionarordencompra")
    public String agregarordencompra(Model modelo) {
        modelo.addAttribute("ordencompra", new ordencompra());
        modelo.addAttribute("listacliente", clienteservice.listarcliente());
        return "ordencompra/formularioordencompra";
    }

    @GetMapping("/adicionarcliente")
    public String adicionarcliente(Model modelo) {
        modelo.addAttribute("cliente", new cliente());
        return "cliente/formulariocliente";
    }

    @GetMapping("/registrarempleado")
    public String registrarempleado(@Valid @ModelAttribute("empleado") empleado e,
            BindingResult errores) {
        if (errores.hasErrors()) {
            System.out.println("Debe diligenciar los campos vacios");
        }
        return "empleado/formularioempleado";
    }

    @GetMapping("/listadeempleados")
    public String listadeempleados(Model modelo) {
        modelo.addAttribute("listaempleados", eservice.listarempleado());
        return "empleado/listaempleado";
    }

    @GetMapping("/agregarempleado")
    public String addempleado(Model modelo) {
        modelo.addAttribute("empleado", new empleado());
        return "empleado/formularioempleado";
    }

    @GetMapping("/listadodecliente")
    public String listacliente(Model modelo) {
        modelo.addAttribute("listacliente", clienteservice.listarcliente());
        return "cliente/listacliente";
    }

    @GetMapping("/listadecentrocosto")
    public String listacentrodecostos(Model modelo) {
        modelo.addAttribute("listacentrocosto", ccservice.listarcentrocosto());
        return "centrocosto/listacentrocosto";
    }

    @GetMapping("/adicionarcentrocosto")
    public String addcentrocosto(Model modelo) {
        modelo.addAttribute("centrocosto", new centrocosto());
        return "centrocosto/formulariocentrocosto";
    }

    @GetMapping("/listtrazabilidad")
    public String listatrazabilidad(Model modelo) {
        modelo.addAttribute("cantidadtrababilidad", tzservice.contaractividades());
        modelo.addAttribute("listatrazabilidad", tzservice.listartrazabilidad());
        return "trazabilidad/listatrazabilidad";
    }

    @GetMapping("/agregartrazabilidad")
    public String agregatrazabilidad(Model modelo) {
        modelo.addAttribute("listaprogram", peservice.listarprogramacion());
        modelo.addAttribute("trazabilidad", new trazabilidad());
        return "trazabilidad/formulariotrazabilidad";
    }
    
    @GetMapping("/listadeprogramacion")
    public String listaprogramacion(Model modelo) {
        modelo.addAttribute("listaprogramacion", peservice.listarprogramacion());
        modelo.addAttribute("listaderpogramaciones", peservice.contadorfilas());
        return "programacion/listarprogramacion";
    }

    @GetMapping("/agregarprogramacion")
    public String agregaprogramacion(Model modelo) {
        modelo.addAttribute("listaservicio", sservice.listarservicio());
        modelo.addAttribute("listaempleado", eservice.listarempleado());
        modelo.addAttribute("programacionevento", new programacionevento());
        return "programacion/formularioprogramacion";
    }

    @GetMapping("/areasempresa")
    public ResponseEntity procesosinternos(Model modelo) {
        var lista = procesointerno.values();
        for (procesointerno l : procesointerno.values()) {

        }

        modelo.addAttribute("proceso", lista);
        return ResponseEntity.ok("procesos internos de la empresa " + procesointerno.values());
    }

    @GetMapping("/procesosinterno")
    public String areas(Model modelo, RedirectAttributes redireccionar) {
        var lista = procesointerno.values();
        for (procesointerno l : procesointerno.values()) {

        }
        redireccionar.addFlashAttribute("proceso", procesointerno.values());
        modelo.addAttribute("proceso", procesointerno.values());
        return "redirect:/";
    }

    @GetMapping("/testvariable")
    public String testprueba(@RequestParam("areaseleccionada") String nombre,
            RedirectAttributes redireccionar,
            Model modelo) {
        System.out.println("el dato recibido es: " + nombre);
        redireccionar.addFlashAttribute("proceso", procesointerno.values());
        redireccionar.addFlashAttribute("mensaje", nombre);
        System.out.println("Estado: " + nombre);
        areasinternas[] area= areasinternas.values();
        
        
        if (nombre.equals(areasinternas.SINASIGNAR.toString())) {
            System.out.println("Este es el codigo 1: "+areasinternas.ASIGNADO.getEstado()+" ** "+areasinternas.ASIGNADO.getValor());
        } else if (nombre.equals(areasinternas.ASIGNADO.toString())) {
            System.out.println("Estas en el proceso de: "+nombre);
        } else if (nombre.equals(areasinternas.EJECUTADO.toString())) {
            System.out.println("\"Estas en el proceso de: "+nombre);
        } else if (nombre.equals(areasinternas.SEGUIMIENTO.toString())) {
            System.out.println("Estas en el proceso de: "+nombre);
        } else if(nombre.equals(areasinternas.COMPLETADO.toString())){
            System.out.println("Estas en el proceso de: "+nombre);
        }else {
            System.out.println("no hay nada");
            String result = (nombre.equals(areasinternas.ASIGNADO))?"cierto":"no cierto";
            System.out.println(result);
        }
        return "redirect:/";
    }
    
    @GetMapping("/eliminarservicio/{codigoservicio}")
    public String eliminarservicio(servicio s){
        System.out.println("el servicio a eliminar tiene el codigo: "+s.getCodigoservicio());
        sservice.eliminarservicio(s);
        return "redirect:/listaservicio";
    }

}
