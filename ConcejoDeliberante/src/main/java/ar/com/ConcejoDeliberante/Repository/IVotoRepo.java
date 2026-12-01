package ar.com.ConcejoDeliberante.Repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import ar.com.ConcejoDeliberante.Entity.Concejal;
import ar.com.ConcejoDeliberante.Entity.DetalleArchivo;
import ar.com.ConcejoDeliberante.Entity.Voto;
import java.util.List;

@Repository
public interface IVotoRepo extends JpaRepository<Voto, Integer>{
	Voto findByConcejalAndDetalleArchivo(Concejal concejal, DetalleArchivo detalleArchivo);
	
	List<Voto> findByDetalleArchivoAndVoto(DetalleArchivo detalleArchivo, String voto);
}
