package ar.com.ConcejoDeliberante.Controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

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
	
}
