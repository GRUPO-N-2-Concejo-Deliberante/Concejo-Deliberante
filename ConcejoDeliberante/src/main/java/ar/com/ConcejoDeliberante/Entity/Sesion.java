package ar.com.ConcejoDeliberante.Entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.OneToOne;

@Entity
public class Sesion {
	@Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    int id;

    @OneToOne
    @JoinColumn(name = "id_orden_del_dia")
    OrdenDelDia ordenDelDia;

    String estado;

    public Sesion() {

    }

    public Sesion(int id, OrdenDelDia ordenDelDia, String estado) {
        this.id = id;
        this.ordenDelDia = ordenDelDia;
        this.estado = estado;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public OrdenDelDia getOrdenDelDia() {
        return ordenDelDia;
    }

    public void setOrdenDelDia(OrdenDelDia ordenDelDia) {
        this.ordenDelDia = ordenDelDia;
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }
}
