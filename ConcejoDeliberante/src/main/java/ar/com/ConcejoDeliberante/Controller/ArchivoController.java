package ar.com.ConcejoDeliberante.Controller;

import java.util.Date;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import ar.com.ConcejoDeliberante.Entity.Actividad;
import ar.com.ConcejoDeliberante.Entity.Archivo;
import ar.com.ConcejoDeliberante.Entity.TipoArchivo;
import ar.com.ConcejoDeliberante.Service.IActivivdad;
import ar.com.ConcejoDeliberante.Service.IArchivo;
import ar.com.ConcejoDeliberante.Service.IComision;
import ar.com.ConcejoDeliberante.Service.IConcejal;
import ar.com.ConcejoDeliberante.Service.ITipoArchivo;
import ar.com.ConcejoDeliberante.ServiceImple.ImpleArchivo;


@Controller
public class ArchivoController {

    @Autowired
    IArchivo archivoService;

    @Autowired
    IConcejal concejalesservice;

    
    @Autowired
    ITipoArchivo tiposService;
    
    @Autowired
    IComision comisionService;
    
    @Autowired
    IActivivdad actividadService;
    
    @GetMapping("/altaArchivo")
    public String mostrarFormulario(Model model) {

        Archivo archivo = new Archivo();

        model.addAttribute("archivo", archivo);
        model.addAttribute("concejales", concejalesservice.concejales());
        model.addAttribute("archivos", archivoService.listar());
        model.addAttribute("tipos", tiposService.archivos());
        model.addAttribute("comisiones", comisionService.comisiones());

        return "Archivo/formulario";
    }

    @PostMapping("/guardarArchivo")
    public String guardarArchivos(Archivo archivo, RedirectAttributes redirect) {
        try {
            archivoService.guardar(archivo);
            redirect.addFlashAttribute("SuccessMessage", "El Archivo fue guardado correctamente");
        } catch (Exception indorr) {
            redirect.addFlashAttribute("WrongMessage", "El archivo no fue guardado correctamente" + indorr.getMessage());
        }
        return "redirect:/altaArchivo";
    }

    @GetMapping("/busquedaArchivo")
	public String resultadoBusqueda(String tipo, Model model) {
    	List<Archivo> archivosEncontrados = archivoService.porTipo(tipo);
		model.addAttribute("archivos", archivosEncontrados);
		model.addAttribute("tipos", tiposService.archivos());
		model.addAttribute("Concejales", concejalesservice.concejales());
		model.addAttribute("comisiones", comisionService.comisiones());
		model.addAttribute("fechas", archivoService.listar());
		model.addAttribute("estados", archivoService.listar());
	return "Archivo/busquedaArchivo";	
	}
    @GetMapping("/busquedaConcejal")
    public String Busqueda(String nombre, Model model) {
    	List<Archivo> archivosEncontrados = archivoService.porConcejal(nombre);
		model.addAttribute("archivos", archivosEncontrados);
		model.addAttribute("Concejales", concejalesservice.concejales());
		model.addAttribute("tipos", tiposService.archivos());
		model.addAttribute("comisiones", comisionService.comisiones());
		model.addAttribute("fechas", archivoService.listar());
		model.addAttribute("estados", archivoService.listar());
	return "Archivo/busquedaArchivo";	
	}
    @GetMapping("/busquedaComicion")
    public String BusquedaComicion(String nombre, Model model) {
    	List<Archivo> archivosEncontrados = archivoService.porComision(nombre);
		model.addAttribute("archivos", archivosEncontrados);
		model.addAttribute("comisiones", comisionService.comisiones());
		model.addAttribute("tipos", tiposService.archivos());
		model.addAttribute("Concejales", concejalesservice.concejales());
		model.addAttribute("fechas", archivoService.listar());
		model.addAttribute("estados", archivoService.listar());
	return "Archivo/busquedaArchivo";	
	}
    @GetMapping("/busquedaFecha")
    public String BusquedaFecha(String fecha, Model model) {
    	List<Archivo> archivosEncontrados = archivoService.porFecha(fecha);
		model.addAttribute("archivos", archivosEncontrados);
		model.addAttribute("fechas", archivoService.listar());
		model.addAttribute("comisiones", comisionService.comisiones());
		model.addAttribute("tipos", tiposService.archivos());
		model.addAttribute("Concejales", concejalesservice.concejales());
		model.addAttribute("estados", archivoService.listar());
	return "Archivo/busquedaArchivo";	
	}
    @GetMapping("/busquedaEstado")
    public String BusquedaEstado(String estado, Model model) {
    	List<Archivo> archivosEncontrados = archivoService.porEstado(estado);
		model.addAttribute("archivos", archivosEncontrados);
		model.addAttribute("estados", archivoService.listar());
		model.addAttribute("comisiones", comisionService.comisiones());
		model.addAttribute("tipos", tiposService.archivos());
		model.addAttribute("Concejales", concejalesservice.concejales());
		model.addAttribute("fechas", archivoService.listar());
	return "Archivo/busquedaArchivo";	
	}

    @GetMapping("/editarArchivo")
    public String mostrarEdicion(@RequestParam("id") int id, Model model) {

        Archivo archivo = archivoService.buscarPorId(id);

        model.addAttribute("archivo", archivo);
        model.addAttribute("archivos", archivoService.listar());
        model.addAttribute("tipos", tiposService.archivos());
        model.addAttribute("concejales", concejalesservice.concejales());
        model.addAttribute("comisiones", comisionService.comisiones());

        return "Archivo/formulario";
    }

}