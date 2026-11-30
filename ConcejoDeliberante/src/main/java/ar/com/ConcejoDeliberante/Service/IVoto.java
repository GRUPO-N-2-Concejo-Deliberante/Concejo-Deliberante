package ar.com.ConcejoDeliberante.Service;

import java.util.List;

import ar.com.ConcejoDeliberante.Entity.Voto;

public interface IVoto {
	void generarVoto(Voto voto);
    List<Voto> listarVotos();
}
