package one.digitalinovation;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.*;
import java.util.stream.Collectors;

import one.digitalinovation.dominio.Bootcamp;
import one.digitalinovation.dominio.Conteudo;
import one.digitalinovation.dominio.Curso;
import one.digitalinovation.dominio.Dev;
import one.digitalinovation.dominio.Mentoria;

public class Main {

	public static void main(String[] args) {
		Curso cursoJava = new Curso();
		cursoJava.setTitulo("Curso Java");
		cursoJava.setDescricao("Curso de java bom demais");
		cursoJava.setCargaHoraria(8);
		
		Curso cursoPhp = new Curso();
		cursoPhp.setTitulo("Curso PHP");
		cursoPhp.setDescricao("Curso de php bom demais");
		cursoPhp.setCargaHoraria(10);
		
		Curso cursoJs = new Curso();
		cursoJs.setTitulo("Curso JS");
		cursoJs.setDescricao("Curso de js bom demais");
		cursoJs.setCargaHoraria(25);
		
		Mentoria mentoria = new Mentoria();
		mentoria.setTitulo("Poo em java");
		mentoria.setDescricao("Imenrsao de pilares de poo");
		mentoria.setData(LocalDateTime.now());
		
		Bootcamp bootcamp = new Bootcamp();
		bootcamp.setInicio(LocalDate.now());
		bootcamp.setFim(bootcamp.getInicio().plusDays(45));
		bootcamp.setNome("Bootcamp proramaendo em java");
		List<Conteudo> conteudosBootcamp = Arrays.asList(cursoJava, cursoJs, cursoPhp, mentoria);
		bootcamp.setConteudos(conteudosBootcamp);
		
		
		Dev pedrao = new Dev();
		pedrao.setNome("Pedro");
		pedrao.inscrever(cursoJava);
		pedrao.progredir();
		
		
		Dev vitora = new Dev();
		vitora.setNome("Vitora");
		vitora.inscrever(bootcamp);
		vitora.progredir();
		vitora.progredir();
		vitora.progredir();
		
		List<Dev> ranking = Arrays.asList(pedrao, vitora).stream().sorted((dev1, dev2) -> Double.compare(dev2.calcularTotalXp(), dev1.calcularTotalXp())).collect(Collectors.toList());
	
		for(Dev dev : ranking) {
			System.out.println(dev.getNome());
		}
	
	
	}
}