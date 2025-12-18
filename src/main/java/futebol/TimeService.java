package futebol;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;

public class TimeService {
	
	@Autowired
	private TimeRepository timeRepository;
	
	public List<Time> listarTimes() {
		return timeRepository.findAll();
	}

}
