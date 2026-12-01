package ar.com.ConcejoDeliberante.Repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import ar.com.ConcejoDeliberante.Entity.Archivo;
import ar.com.ConcejoDeliberante.Entity.Concejal;
import ar.com.ConcejoDeliberante.Entity.TipoArchivo;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;



@Repository
public interface IArchivoRepo extends JpaRepository<Archivo, Integer>{
	Archivo  findByIdArchivo(int idArchivo);
	List<Archivo>findByTipoArchivo_Nombre(String nombre);
	List<Archivo>findByConcejal_Nombre(String nombre);
	List<Archivo>findByComision_Nombre(String nombre);
	
	List<Archivo>findByfecha(String fecha);
	List<Archivo>findByestado(String estado);
	
}

