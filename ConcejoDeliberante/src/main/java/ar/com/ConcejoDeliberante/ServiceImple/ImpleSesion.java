package ar.com.ConcejoDeliberante.ServiceImple;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import ar.com.ConcejoDeliberante.Entity.Actividad;
import ar.com.ConcejoDeliberante.Entity.OrdenDelDia;
import ar.com.ConcejoDeliberante.Entity.Sesion;
import ar.com.ConcejoDeliberante.Repository.IRepoActividad;
import ar.com.ConcejoDeliberante.Repository.ISesionRepo;
import ar.com.ConcejoDeliberante.Service.IActivivdad;
import ar.com.ConcejoDeliberante.Service.ISesion;

@Service
public class ImpleSesion implements ISesion {

    @Autowired
    private ISesionRepo SesionRepo;
    @Autowired
    private IRepoActividad ActividadRepo;
    @Autowired
    private IActivivdad actividadService;
    @Override
    public void iniciarSesion(OrdenDelDia ordenDelDia) {

        Sesion sesionExistente = SesionRepo.findByOrdenDelDia_Id(ordenDelDia.getId());

        if (sesionExistente == null) {

            Sesion nuevaSesion = new Sesion();

            nuevaSesion.setOrdenDelDia(ordenDelDia);
            nuevaSesion.setEstado("EN CURSO");

            SesionRepo.save(nuevaSesion);
        }
    }

    @Override
    public List<Sesion> listarSesion() {

        return SesionRepo.findAll();
    }

    @Override
    public Sesion porID(int id) {

        return SesionRepo.findSesionById(id);
    }

    @Override
    public void finalizarSesion(int id) {

        Sesion sesion = SesionRepo.findSesionById(id);
        if (sesion != null) {
            sesion.setEstado("FINALIZADA");
            SesionRepo.save(sesion);
            Actividad actividad = sesion.getOrdenDelDia().getActividad();
            actividad.setEstado("SESIONADA");
            ActividadRepo.save(actividad);

        }
    }
}
