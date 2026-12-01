
package ar.com.ConcejoDeliberante.ServiceImple;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import ar.com.ConcejoDeliberante.Entity.Actividad;
import ar.com.ConcejoDeliberante.Entity.Archivo;
import ar.com.ConcejoDeliberante.Entity.Concejal;
import ar.com.ConcejoDeliberante.Entity.DetalleArchivo;
import ar.com.ConcejoDeliberante.Entity.OrdenDelDia;
import ar.com.ConcejoDeliberante.Entity.Sesion;
import ar.com.ConcejoDeliberante.Entity.Voto;

import ar.com.ConcejoDeliberante.Repository.IConcejalRepo;
import ar.com.ConcejoDeliberante.Repository.IDetalleArchivoRepo;
import ar.com.ConcejoDeliberante.Repository.IRepoActividad;
import ar.com.ConcejoDeliberante.Repository.ISesionRepo;
import ar.com.ConcejoDeliberante.Repository.IVotoRepo;
import ar.com.ConcejoDeliberante.Repository.IArchivoRepo;

import ar.com.ConcejoDeliberante.Service.ISesion;

@Service
public class ImpleSesion implements ISesion {

	@Autowired
	private ISesionRepo SesionRepo;

	@Autowired
	private IConcejalRepo concejalRepo;

	@Autowired
	private IVotoRepo votoRepo;

	@Autowired
	private IDetalleArchivoRepo detalleArchivoRepo;

	@Autowired
	private IRepoActividad ActividadRepo;

	@Autowired
	private IArchivoRepo archivoRepo;

	@Override
	public void iniciarSesion(OrdenDelDia ordenDelDia) {

		Sesion sesionExistente = SesionRepo.findByOrdenDelDia_Id(ordenDelDia.getId());

		if (sesionExistente == null) {

			Sesion nuevaSesion = new Sesion();

			nuevaSesion.setOrdenDelDia(ordenDelDia);
			nuevaSesion.setEstado("EN CURSO");

			SesionRepo.save(nuevaSesion);
		}
	}

	@Override
	public List<Sesion> listarSesion() {

		return SesionRepo.findAll();
	}

	@Override
	public Sesion porID(int id) {

		return SesionRepo.findSesionById(id);
	}

	@Override
	public void finalizarSesion(int id) {

		Sesion sesion = SesionRepo.findSesionById(id);

		if (sesion != null && sesion.getEstado().equals("EN CURSO")) {

			sesion.setEstado("FINALIZADA");
			SesionRepo.save(sesion);

			Actividad actividad = sesion.getOrdenDelDia().getActividad();

			actividad.setEstado("SESIONADA");
			ActividadRepo.save(actividad);
		}
	}

	@Override
	public Voto registrarVoto(int idSesion, int idDetalleArchivo, String voto, String nombreUsuario) {

		Sesion sesion = SesionRepo.findSesionById(idSesion);

		if (sesion == null || !sesion.getEstado().equals("EN CURSO")) {
			return null;
		}

		DetalleArchivo detalleArchivo = detalleArchivoRepo.findDetalleArchivoById(idDetalleArchivo);

		if (detalleArchivo == null) {
			return null;
		}

		if (detalleArchivo.getDetalle().getId() != sesion.getOrdenDelDia().getId()) {
			return null;
		}

		if (voto == null || (!voto.equals("APROBADO") && !voto.equals("DESAPROBADO") && !voto.equals("A COMISION"))) {
			return null;
		}

		Concejal concejal = concejalRepo.findByNombreUsuario(nombreUsuario);

		if (concejal == null) {
			return null;
		}

		Voto votoExistente = votoRepo.findByConcejalAndDetalleArchivo(concejal, detalleArchivo);

		if (votoExistente == null) {

			Voto nuevoVoto = new Voto();

			nuevoVoto.setConcejal(concejal);
			nuevoVoto.setDetalleArchivo(detalleArchivo);
			nuevoVoto.setVoto(voto);

			votoExistente = votoRepo.save(nuevoVoto);

		} else {

			votoExistente.setVoto(voto);

			votoExistente = votoRepo.save(votoExistente);
		}

		int aprobados = votoRepo.findByDetalleArchivoAndVoto(detalleArchivo, "APROBADO").size();

		int desaprobados = votoRepo.findByDetalleArchivoAndVoto(detalleArchivo, "DESAPROBADO").size();

		int comision = votoRepo.findByDetalleArchivoAndVoto(detalleArchivo, "A COMISION").size();

		int totalVotos = aprobados + desaprobados + comision;

		int totalConcejales = concejalRepo.findAll().size();

		if (totalVotos == totalConcejales) {

			int mayor;

			if (aprobados >= desaprobados && aprobados >= comision) {
				mayor = aprobados;

			} else if (desaprobados >= aprobados && desaprobados >= comision) {
				mayor = desaprobados;

			} else {
				mayor = comision;
			}

			int cantidadMayor = 0;

			if (aprobados == mayor) {
				cantidadMayor = cantidadMayor + 1;
			}

			if (desaprobados == mayor) {
				cantidadMayor = cantidadMayor + 1;
			}

			if (comision == mayor) {
				cantidadMayor = cantidadMayor + 1;
			}

			if (cantidadMayor > 1) {
				detalleArchivo.getArchivo().setEstado("SIN RESOLUCION");

			} else if (aprobados == mayor) {
				detalleArchivo.getArchivo().setEstado("APROBADO");

			} else if (desaprobados == mayor) {
				detalleArchivo.getArchivo().setEstado("DESAPROBADO");

			} else {
				detalleArchivo.getArchivo().setEstado("A COMISION");
			}

			archivoRepo.save(detalleArchivo.getArchivo());
		}

		return votoExistente;
	}

	@Override
	public void resolverEmpate(int idSesion, int idDetalleArchivo, String estado) {

		Sesion sesion = SesionRepo.findSesionById(idSesion);

		if (sesion == null || !sesion.getEstado().equals("EN CURSO")) {
			return;
		}

		DetalleArchivo detalleArchivo = detalleArchivoRepo.findDetalleArchivoById(idDetalleArchivo);

		if (detalleArchivo == null) {
			return;
		}

		if (detalleArchivo.getDetalle().getId() != sesion.getOrdenDelDia().getId()) {
			return;
		}

		Archivo archivo = detalleArchivo.getArchivo();

		if (!archivo.getEstado().equals("SIN RESOLUCION")) {
			return;
		}

		if (estado == null
				|| (!estado.equals("APROBADO") && !estado.equals("DESAPROBADO") && !estado.equals("A COMISION"))) {
			return;
		}

		archivo.setEstado(estado);

		archivoRepo.save(archivo);
	}

}
