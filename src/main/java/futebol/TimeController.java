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
@RequestMapping("/api/times")
public class TimeController {
	
	@Autowired
	TimeRepository timeRepository;
	
	@PutMapping("/{id}")
	public Time atualizarTime (@PathVariable Long id, @RequestBody Time time) {
		Optional<Time> oTime = timeRepository.findById(id);
		if(oTime.isPresent()) {
			Time t = oTime.get();
			t.setNome(time.getNome());
			t.setAnoFundacao(time.getAnoFundacao());
			t.setCidade(time.getCidade());
			return timeRepository.save(t);
			}
			return null;
			}
	
	@GetMapping
	public List<Time> listarTimes(){
		return timeRepository.findAll();
	}
	
	@PostMapping
	public Time CriarTime(@RequestBody Time time) {
		return timeRepository.save(time);
	}
	
	@DeleteMapping("/{id}")
	public void excluirTime(@PathVariable Long id) {
		timeRepository.deleteById(id);
	}

}
