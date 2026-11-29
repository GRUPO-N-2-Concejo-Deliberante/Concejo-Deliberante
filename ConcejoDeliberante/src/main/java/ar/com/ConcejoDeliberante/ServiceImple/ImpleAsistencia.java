
package ar.com.ConcejoDeliberante.ServiceImple;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import ar.com.ConcejoDeliberante.Entity.Asistencia;
import ar.com.ConcejoDeliberante.Entity.Concejal;
import ar.com.ConcejoDeliberante.Entity.DetalleAsistencia;
import ar.com.ConcejoDeliberante.Repository.IAsistenciaRepo;
import ar.com.ConcejoDeliberante.Repository.IDetalleAsistenciaRepo;
import ar.com.ConcejoDeliberante.Service.IAsistencia;
import ar.com.ConcejoDeliberante.Service.IDetalleAsistencia;

@Service
public class ImpleAsistencia implements IAsistencia {

    @Autowired
    IAsistenciaRepo AsistenciaRepo;

    @Autowired
    IDetalleAsistenciaRepo detAsistenciaRepo;

    @Override
    public void RegistrarAsistencia(DetalleAsistencia detalle, Concejal concejal) {

        Asistencia asi = AsistenciaRepo.findByActividad(
                detalle.getAsistencia().getActividad());

        if (asi == null) {
            asi = new Asistencia();
            asi.setActividad(detalle.getAsistencia().getActividad());
            asi = AsistenciaRepo.save(asi);
        }

        boolean existe = false;

        List<DetalleAsistencia> detalles = detAsistenciaRepo.findByAsistencia(asi);

        for (DetalleAsistencia da : detalles) {

            if (da.getConcejal().getId() == concejal.getId()) {
                existe = true;
                break;
            }
        }

        if (!existe) {

            detalle.setAsistencia(asi);
            detalle.setConcejal(concejal);

            detAsistenciaRepo.save(detalle);
        }
    }

    @Override
    public List<Asistencia> asistencias() {
        return AsistenciaRepo.findAll();
    }
}

