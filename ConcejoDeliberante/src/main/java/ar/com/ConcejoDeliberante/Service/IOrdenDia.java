package ar.com.ConcejoDeliberante.Service;

import java.util.List;

import ar.com.ConcejoDeliberante.Entity.Archivo;
import ar.com.ConcejoDeliberante.Entity.OrdenDelDia;

public interface IOrdenDia {
	void generarDetalle(OrdenDelDia detalle, Archivo archivo);
	List<OrdenDelDia> listarDetalle();
	OrdenDelDia porID(int id);
}
