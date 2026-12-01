package ar.com.ConcejoDeliberante.Service;

import java.util.List;

import ar.com.ConcejoDeliberante.Entity.OrdenDelDia;
import ar.com.ConcejoDeliberante.Entity.Sesion;
import ar.com.ConcejoDeliberante.Entity.Voto;

public interface ISesion {
	void iniciarSesion(OrdenDelDia ordenDelDia);

    List<Sesion> listarSesion();

    Sesion porID(int id);

    void finalizarSesion(int id);
    Voto registrarVoto(int idSesion, int idDetalleArchivo, String voto, String nombreUsuario);
    void resolverEmpate(int idSesion, int idDetalleArchivo, String estado);
}
