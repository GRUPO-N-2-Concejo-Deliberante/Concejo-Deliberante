package ar.com.ConcejoDeliberante.Repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import ar.com.ConcejoDeliberante.Entity.Sesion;
import java.util.List;

@Repository
public interface ISesionRepo extends JpaRepository<Sesion, Integer> {

	Sesion findByOrdenDelDia_Id(int id);
	Sesion findSesionById(int id);
}
