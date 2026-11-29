package ar.com.ConcejoDeliberante.ServiceImple;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import ar.com.ConcejoDeliberante.Entity.Concejal;
import ar.com.ConcejoDeliberante.Entity.DetalleAsistencia;
import ar.com.ConcejoDeliberante.Repository.IConcejalRepo;
import ar.com.ConcejoDeliberante.Repository.IDetalleAsistenciaRepo;
import ar.com.ConcejoDeliberante.Service.IDetalleAsistencia;

@Service
public class ImpleDetalleAsistencia implements IDetalleAsistencia {

    @Autowired
    private IDetalleAsistenciaRepo detalleAsistenciaRepo;
    
    @Override  
    public void guardarAsistencia(DetalleAsistencia detAsistencia) {
        
        
            detalleAsistenciaRepo.save(detAsistencia);
        
    }

    @Override
    public List<DetalleAsistencia> listarAsistencia() {
        return detalleAsistenciaRepo.findAll();
    }

}
