package futebol;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;

public class PartidaService {
	
	@Autowired
	private PartidaRepository partidaRepository;
	
	public List<Partida> listarPartidas() {
		return partidaRepository.findAll();
	}

}
