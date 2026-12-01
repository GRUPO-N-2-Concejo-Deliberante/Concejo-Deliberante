package ar.com.ConcejoDeliberante.Entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;

@Entity
public class DetalleArchivo {

	@Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    int id;

    @ManyToOne
    @JoinColumn(name = "id_detalle")
    OrdenDelDia detalle;

    @ManyToOne
    @JoinColumn(name = "id_archivo")
    Archivo archivo;

	public DetalleArchivo() {
	}

	public DetalleArchivo(int id, OrdenDelDia detalle, Archivo archivo) {
		this.id = id;
		this.detalle = detalle;
		this.archivo = archivo;
	}

	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}

	public OrdenDelDia getDetalle() {
		return detalle;
	}

	public void setDetalle(OrdenDelDia detalle) {
		this.detalle = detalle;
	}

	public Archivo getArchivo() {
		return archivo;
	}

	public void setArchivo(Archivo archivo) {
		this.archivo = archivo;
	}
    
    
	
}
