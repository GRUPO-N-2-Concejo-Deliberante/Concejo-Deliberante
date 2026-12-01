package ar.com.ConcejoDeliberante.ServiceImple;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import ar.com.ConcejoDeliberante.Entity.Archivo;
import ar.com.ConcejoDeliberante.Entity.Comision;
import ar.com.ConcejoDeliberante.Entity.Concejal;
import ar.com.ConcejoDeliberante.Entity.TipoArchivo;
import ar.com.ConcejoDeliberante.Repository.IArchivoRepo;
import ar.com.ConcejoDeliberante.Service.IArchivo;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;

@Service
public class ImpleArchivo implements IArchivo {

	@Autowired
	IArchivoRepo archivoRepo;

	@Override
	public void guardar(Archivo archivo) {

		if (archivo.getIdArchivo() != 0) {

			Archivo archivoExistente = archivoRepo.findByIdArchivo(archivo.getIdArchivo());

			if (archivoExistente != null) {

				if (!"A COMISION".equals(archivoExistente.getEstado())) {
					return;
				}

				archivoExistente.setComision(archivo.getComision());

				archivoRepo.save(archivoExistente);
			}

		} else {

			archivo.setEstado("Pendiente");
			archivoRepo.save(archivo);
		}
	}

	@Override
	public List<Archivo> listar() {

		return archivoRepo.findAll();
	}

	@Override
	public Archivo buscarPorId(int idArchivo) {

		return archivoRepo.findByIdArchivo(idArchivo);
	}

	@Override
	public List<Archivo> porTipo(String nombreTipo) {
		
		return archivoRepo.findByTipoArchivo_Nombre(nombreTipo);
	}

	@Override
	public List<Archivo> porConcejal(String nombre) {
	
		return archivoRepo.findByConcejal_Nombre(nombre);
	}

	@Override
	public List<Archivo> porComision(String nombre) {
		
		return archivoRepo.findByComision_Nombre(nombre);
	}

	@Override
	public List<Archivo> porFecha(String fecha) {
	
		return archivoRepo.findByfecha(fecha);
	}

	@Override
	public List<Archivo> porEstado(String estado) {
		
		return archivoRepo.findByestado(estado);
	}

}
