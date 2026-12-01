package ar.com.ConcejoDeliberante.Service;

import java.util.List;

import ar.com.ConcejoDeliberante.Entity.Asistencia;
import ar.com.ConcejoDeliberante.Entity.Concejal;
import ar.com.ConcejoDeliberante.Entity.DetalleAsistencia;

public interface IAsistencia {

	void RegistrarAsistencia(DetalleAsistencia detalle, Concejal concejal);
	List<Asistencia> asistencias();
	
 }
