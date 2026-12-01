package ar.com.ConcejoDeliberante.Repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import ar.com.ConcejoDeliberante.Entity.DetalleArchivo;

@Repository
public interface IDetalleArchivoRepo extends JpaRepository<DetalleArchivo, Integer>{
	DetalleArchivo findDetalleArchivoById(int id);
}
