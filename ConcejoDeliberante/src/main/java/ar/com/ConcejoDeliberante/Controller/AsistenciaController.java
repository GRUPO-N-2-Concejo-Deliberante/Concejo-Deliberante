
package ar.com.ConcejoDeliberante.Controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import ar.com.ConcejoDeliberante.Entity.Asistencia;
import ar.com.ConcejoDeliberante.Entity.Concejal;
import ar.com.ConcejoDeliberante.Entity.DetalleAsistencia;
import ar.com.ConcejoDeliberante.Service.IActivivdad;
import ar.com.ConcejoDeliberante.Service.IAsistencia;
import ar.com.ConcejoDeliberante.Service.IConcejal;

@Controller
public class AsistenciaController {

    @Autowired
    IAsistencia asistenciaService;

    @Autowired
    IConcejal concejalService;

    @Autowired
    IActivivdad actividadService;

    @GetMapping("/asistencias")
    public String vistaUnica(Model model) {

        DetalleAsistencia detalle = new DetalleAsistencia();
        detalle.setAsistencia(new Asistencia());

        model.addAttribute("detalle", detalle);
        model.addAttribute("asistencias", asistenciaService.asistencias());
        model.addAttribute("concejales", concejalService.concejales());
        model.addAttribute("actividades", actividadService.listarActividadad());

        return "Asistencias/formularioAsistencia";
    }

    @PostMapping("/asistencias/guardar")
    public String guardar(DetalleAsistencia detalle,
                          @RequestParam("idConcejal") int idConcejal) {

        Concejal concejal = concejalService.porId(idConcejal);

        asistenciaService.RegistrarAsistencia(detalle, concejal);

        return "redirect:/asistencias";
    }
}
