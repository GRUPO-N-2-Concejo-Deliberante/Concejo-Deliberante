package ar.com.ConcejoDeliberante.Repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import ar.com.ConcejoDeliberante.Entity.Actividad;
import ar.com.ConcejoDeliberante.Entity.OrdenDelDia;
import java.util.List;


@Repository
public interface IOrdenRepo extends JpaRepository<OrdenDelDia, Integer> {
	
	OrdenDelDia  findById(int id);
	OrdenDelDia  findByActividad(Actividad actividad);
}
