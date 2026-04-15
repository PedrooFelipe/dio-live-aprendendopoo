package one.digitalinovation.dominio;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class Dev {
	private String nome;
	private List<Conteudo> conteudosInscritos = new ArrayList<>();
	private List<Conteudo> conteudosConcluidos = new ArrayList<>();
	
	
	public void inscrever(Conteudo conteudos) {
		if(conteudosInscritos.contains(conteudos)) {
			System.err.println("Voce ja foi inscrito nesse conteudo");
		}else {
			conteudosInscritos.add(conteudos);			
		}
	}
	
	public void inscrever(Bootcamp bootcamp) {
		for(Conteudo conteudo : bootcamp.getConteudo()) {
			inscrever(conteudo);
		}
		bootcamp.getDevs().add(this);
		// outra alternativa
		//bootcamp.getConteudos().stream().forEach(this::inscrever);
	}
	public void progredir() {
		Optional<Conteudo> conteudo = conteudosInscritos.stream().findFirst();
		if(conteudo.isPresent()) {
			conteudosConcluidos.add(conteudo.get());
			conteudosInscritos.remove(conteudo.get());
		}else {
			System.err.println("Voce nao esta inscrito em mais nenhum conteudo");
		}
	}
	
	public double calcularTotalXp() {
		return conteudosConcluidos.stream()
				.mapToDouble(conteudo -> conteudo.calcularXp())
				.sum();
	}
	
	
	public String getNome() {
		return nome;
	}
	public void setNome(String nome) {
		this.nome = nome;
	}

	
}
