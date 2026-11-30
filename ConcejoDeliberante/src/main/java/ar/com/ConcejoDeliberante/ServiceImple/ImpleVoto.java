package ar.com.ConcejoDeliberante.ServiceImple;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import ar.com.ConcejoDeliberante.Entity.Voto;
import ar.com.ConcejoDeliberante.Repository.IVotoRepo;
import ar.com.ConcejoDeliberante.Service.IVoto;

@Service
public class ImpleVoto implements IVoto {

	@Autowired
	IVotoRepo votoRepo;

	@Override
	public void generarVoto(Voto voto) {

		Voto existente = votoRepo.findByConcejalAndDetalleArchivo(voto.getConcejal(), voto.getDetalleArchivo());

		if (existente == null) {
			votoRepo.save(voto);
		}
	}

	

	@Override
	public List<Voto> listarVotos() {

		return votoRepo.findAll();
	}

}
