package ar.com.ConcejoDeliberante.Service;

import ar.com.ConcejoDeliberante.Entity.Archivo;
import ar.com.ConcejoDeliberante.Entity.Comision;
import ar.com.ConcejoDeliberante.Entity.Concejal;
import ar.com.ConcejoDeliberante.Entity.TipoArchivo;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;

public interface IArchivo {
void guardar (Archivo archivo);
List <Archivo> listar();
Archivo buscarPorId(int idArchivo);
List<Archivo> porTipo(String nombreTipo);
List<Archivo>porConcejal(String nombre);
List<Archivo>porComision(String nombre);
List<Archivo>porFecha(String fecha);
List<Archivo>porEstado(String estado);
}

