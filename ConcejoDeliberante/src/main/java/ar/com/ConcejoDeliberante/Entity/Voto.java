package ar.com.ConcejoDeliberante.Entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;

@Entity
public class Voto {
	@Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    int id;

    @ManyToOne
    @JoinColumn(name = "id_concejal")
    Concejal concejal;

    @ManyToOne
    @JoinColumn(name = "id_detalle_archivo")
    DetalleArchivo detalleArchivo;

    String decision;

    public Voto() {
    }

    public Voto(int id, Concejal concejal, DetalleArchivo detalleArchivo, String decision) {
        this.id = id;
        this.concejal = concejal;
        this.detalleArchivo = detalleArchivo;
        this.decision = decision;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public Concejal getConcejal() {
        return concejal;
    }

    public void setConcejal(Concejal concejal) {
        this.concejal = concejal;
    }

    public DetalleArchivo getDetalleArchivo() {
        return detalleArchivo;
    }

    public void setDetalleArchivo(DetalleArchivo detalleArchivo) {
        this.detalleArchivo = detalleArchivo;
    }

    public String getDecision() {
        return decision;
    }

    public void setDecision(String decision) {
        this.decision = decision;
    }
}

