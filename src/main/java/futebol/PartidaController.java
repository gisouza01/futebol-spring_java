package futebol;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/partidas")
public class PartidaController {
	
	@Autowired
	PartidaRepository partidaRepository;
	
	@PutMapping("/{id}")
	public Partida atualizarPartida (@PathVariable Long id, @RequestBody Partida partida) {
		Optional<Partida> aPartida = partidaRepository.findById(id);
		if(aPartida.isPresent()) {
			Partida p = aPartida.get();
			p.setData(partida.getData());
			p.setLocal(partida.getLocal());
			p.setPlacarCasa(partida.getPlacarCasa());
			p.setPlacarVisitante(partida.getPlacarVisitante());
			p.setStatus(partida.getStatus());
			return partidaRepository.save(p);
			}
			return null;
			}
	
	@GetMapping
	public List<Partida> listarPartidas() {
		return partidaRepository.findAll();
		}
	
	@PostMapping
	public Partida criarPartida(@RequestBody Partida partida) {
		return partidaRepository.save(partida);
		}
	
	@DeleteMapping("/{id}")
	public void excluirPartida(@PathVariable Long id) {
		partidaRepository.deleteById(id);
	}

}
