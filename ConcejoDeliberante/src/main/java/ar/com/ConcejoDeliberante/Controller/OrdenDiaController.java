package ar.com.ConcejoDeliberante.Controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import ar.com.ConcejoDeliberante.Entity.Archivo;
import ar.com.ConcejoDeliberante.Entity.OrdenDelDia;
import ar.com.ConcejoDeliberante.Service.IActivivdad;
import ar.com.ConcejoDeliberante.Service.IArchivo;
import ar.com.ConcejoDeliberante.Service.IOrdenDia;
import ar.com.ConcejoDeliberante.Service.IDetalleArchivo;

@Controller
public class OrdenDiaController {

	@Autowired
	IOrdenDia detalleService;
	@Autowired
	IActivivdad actividadService;
	@Autowired
	IArchivo archivoService;
	@Autowired
	IDetalleArchivo detalleArchivoSercive;

	@GetMapping("/altaDetalle")
	public String cargaRol(Model model) {
		OrdenDelDia detalle = new OrdenDelDia();
		model.addAttribute("detalle", detalle);
		model.addAttribute("detalles", detalleService.listarDetalle());
		model.addAttribute("actividades", actividadService.listarActividadad());
		model.addAttribute("archivos", archivoService.listar());
		return "Detalle/formularioDetalle";

	}

	@PostMapping("/guardarDetalle")
	public String guardar(OrdenDelDia detalle, @RequestParam("idArchivo") int idArchivo) {

		Archivo archivo = archivoService.buscarPorId(idArchivo);

		detalleService.generarDetalle(detalle, archivo);

		return "redirect:/altaDetalle";
	}

	@GetMapping("/eliminarArchivoDetalle")
	public String eliminarArchivoDetalle(@RequestParam("id") int id) {

		detalleArchivoSercive.eliminar(id);

		return "redirect:/altaDetalle";
	}
}
