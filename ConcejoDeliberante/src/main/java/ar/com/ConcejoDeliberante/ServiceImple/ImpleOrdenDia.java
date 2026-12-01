package ar.com.ConcejoDeliberante.ServiceImple;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import ar.com.ConcejoDeliberante.Entity.Archivo;
import ar.com.ConcejoDeliberante.Entity.OrdenDelDia;
import ar.com.ConcejoDeliberante.Entity.DetalleArchivo;
import ar.com.ConcejoDeliberante.Repository.IOrdenRepo;
import ar.com.ConcejoDeliberante.Repository.IRepoActividad;
import ar.com.ConcejoDeliberante.Service.IOrdenDia;
import ar.com.ConcejoDeliberante.Service.IDetalleArchivo;
import jakarta.transaction.Transactional;

@Service
public class ImpleOrdenDia implements IOrdenDia{
	
	
	@Autowired
	private IOrdenRepo ordenRepo;
	
	@Autowired
    IDetalleArchivo detalleArchivoImple;

	 @Override
	    public void generarDetalle(OrdenDelDia detalle, Archivo archivo) {

	        OrdenDelDia det =ordenRepo.findByActividad(detalle.getActividad());

	        if (det == null) {
	            ordenRepo.save(detalle);
	            det = detalle;
	        }
	        boolean existe = false;
	        for (DetalleArchivo da : det.getArchivos()) {
	            if (da.getArchivo().getIdArchivo() == archivo.getIdArchivo()) {
	                existe = true;
	                break;
	            }
	        }
	        if (!existe) {
	            DetalleArchivo da = new DetalleArchivo();
	            da.setDetalle(det);
	            da.setArchivo(archivo);
	            detalleArchivoImple.guardar(da);
	        }
	    }

	@Override
	public List<OrdenDelDia> listarDetalle() {
		
		return ordenRepo.findAll();
	}

	@Override
	public OrdenDelDia porID(int id) {
		
		return ordenRepo.findById(id);
	}

}
