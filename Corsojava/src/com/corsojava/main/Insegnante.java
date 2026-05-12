package com.corsojava.main;

/*
 * Ep 30- Ereditarietà/Inheritance
 * 
 * è quel meccanismo che permette ad una classe di derivare da un altra classe metodi e attributi
 * creiamo classi figlie: Studente e Insegnante
 * metodi e attributi aggiuntivi
 * overriding dei metodi
 * costruttore classi figlie e super keyword
 * 
 */
public class Insegnante extends Persona {
	
//	String materiaInsegnate = "Italiano";
//	String[] classi = {"1A", "2A", "3A"};
	String materiaInsegnate;

	Insegnante(String nome, String cognome, String materiaInsegnate) {
		super(nome, cognome);
		
		this.materiaInsegnate = materiaInsegnate;
		
	}
	
	void insegna() {
		System.out.println("Sto insegnado...");
	}
	
	@Override
	void saluta() {
	    System.out.println("Buongiorno Pivello!");
	}

}
