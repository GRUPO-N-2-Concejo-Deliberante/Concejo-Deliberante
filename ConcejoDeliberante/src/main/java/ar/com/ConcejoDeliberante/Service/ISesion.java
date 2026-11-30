package ar.com.ConcejoDeliberante.Service;

import java.util.List;

import ar.com.ConcejoDeliberante.Entity.OrdenDelDia;
import ar.com.ConcejoDeliberante.Entity.Sesion;

public interface ISesion {
	void iniciarSesion(OrdenDelDia ordenDelDia);

    List<Sesion> listarSesion();

    Sesion porID(int id);

    void finalizarSesion(int id);
}
