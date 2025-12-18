package futebol;

import java.util.List;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;

@Entity
public class Partida {
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;
	private String data;
	private String local;
	private int placarCasa;
	private int placarVisitante;
	private String status;
	
	@ManyToOne
	@JoinColumn(name = "time_casa_id")
	private Time timeCasa;

	@ManyToOne
	@JoinColumn(name = "time_visitante_id")
	private Time timeVisitante;
	
	@OneToMany(mappedBy = "partida")
	private List<Estatistica> estatisticas;
	
	public List<Estatistica> getEstatisticas() {
		return estatisticas;
	}
	public void setEstatisticas(List<Estatistica> estatisticas) {
		this.estatisticas = estatisticas;
	}
	public Time getTimeCasa() {
		return timeCasa;
	}
	public void setTimeCasa(Time timeCasa) {
		this.timeCasa = timeCasa;
	}
	public Time getTimeVisitante() {
		return timeVisitante;
	}
	public void setTimeVisitante(Time timeVisitante) {
		this.timeVisitante = timeVisitante;
	}
	public Long getId() {
		return id;
	}
	public void setId(Long id) {
		this.id = id;
	}
	public String getData() {
		return data;
	}
	public void setData(String data) {
		this.data = data;
	}
	public String getLocal() {
		return local;
	}
	public void setLocal(String local) {
		this.local = local;
	}

	public int getPlacarCasa() {
		return placarCasa;
	}
	
	public void setPlacarCasa(int placarCasa) {
		this.placarCasa = placarCasa;
	}
	
	public int getPlacarVisitante() {
		return placarVisitante;
	}
	public void setPlacarVisitante(int placarVisitante) {
		this.placarVisitante = placarVisitante;
	}
	public String getStatus() {
		return status;
	}
	public void setStatus(String status) {
		this.status = status;
	}
	
	

}
