package futebol;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;

public class JogadorService {
	
	@Autowired
	private JogadorRepository jogadorRepository;
	
	public List<Jogador> listarJogadores() {
		return jogadorRepository.findAll();
	}



}
