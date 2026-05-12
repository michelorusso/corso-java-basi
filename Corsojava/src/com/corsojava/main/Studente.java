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
public class Studente extends Persona {
	
//	String materiaPreferita = "Storia";
	String materiaPreferita;
//	String classe = "2D";
//	int[] votiStoria = {9,9,9};

	Studente(String nome, String cognome, String materiaPreferita) {
		// super: richiama il costruttore della classe padre (Persona)
		// per inizializzare i campi ereditati (nome e cognome).
		// In questo modo si evita di duplicare la logica di inizializzazione nel figlio
		super(nome, cognome);
		this.materiaPreferita = materiaPreferita;
	}
	
	void studia() {
		System.out.println("Sto studiando...");
	}
	
	@Override
	void saluta() {
	    System.out.println("Buongiorno prof!");
	}
	
}
