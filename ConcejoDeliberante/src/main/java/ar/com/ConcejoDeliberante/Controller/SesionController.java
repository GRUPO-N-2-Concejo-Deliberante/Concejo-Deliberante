
package ar.com.ConcejoDeliberante.Controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.security.core.Authentication;

import jakarta.servlet.http.HttpSession;

import ar.com.ConcejoDeliberante.Entity.OrdenDelDia;
import ar.com.ConcejoDeliberante.Service.IOrdenDia;
import ar.com.ConcejoDeliberante.Service.ISesion;

@Controller
public class SesionController {

	@Autowired
	ISesion sesionService;

	@Autowired
	IOrdenDia ordenDiaService;

	@GetMapping("/listarSesiones")
	public String listarSesiones(Model model) {
		model.addAttribute("sesiones", sesionService.listarSesion());
		return "Sesion/listarSesiones";
	}

	@PostMapping("/iniciarSesion")
	public String iniciarSesion(@RequestParam("idOrden") int idOrden) {

		OrdenDelDia orden = ordenDiaService.porID(idOrden);

		sesionService.iniciarSesion(orden);

		return "redirect:/listarSesiones";
	}

	@PostMapping("/finalizarSesion")
	public String finalizarSesion(@RequestParam("id") int id) {

		sesionService.finalizarSesion(id);

		return "redirect:/listarSesiones";
	}

	@GetMapping("/votarSesion")
	public String votarSesion(@RequestParam(value = "idSesion", required = false) Integer idSesion, Model model,
			HttpSession session) {

		if (idSesion != null) {
			session.setAttribute("idSesionVotacion", idSesion);
		} else {
			idSesion = (Integer) session.getAttribute("idSesionVotacion");
		}

		if (idSesion == null) {
			return "redirect:/listarSesiones";
		}

		model.addAttribute("sesion", sesionService.porID(idSesion));

		return "Sesion/votarSesion";
	}

	@PostMapping("/registrarVoto")
	public String registrarVoto(@RequestParam("idSesion") int idSesion,
			@RequestParam("idDetalleArchivo") int idDetalleArchivo, @RequestParam("voto") String voto,
			Authentication authentication, HttpSession session) {

		session.setAttribute("idSesionVotacion", idSesion);

		sesionService.registrarVoto(idSesion, idDetalleArchivo, voto, authentication.getName());

		return "redirect:/votarSesion";
	}

	@PostMapping("/resolverEmpate")
	public String resolverEmpate(@RequestParam("idSesion") int idSesion,
			@RequestParam("idDetalleArchivo") int idDetalleArchivo, @RequestParam("estado") String estado,
			HttpSession session) {

		session.setAttribute("idSesionVotacion", idSesion);

		sesionService.resolverEmpate(idSesion, idDetalleArchivo, estado);

		return "redirect:/votarSesion";
	}
}
