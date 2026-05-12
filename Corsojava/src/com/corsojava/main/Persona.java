package com.corsojava.main;

public class Persona {

	String nome; // Le caratteristiche di una persona
	String cognome;
//	int eta;
//	String colorePreferito;
//	static int numeroPersone; // static: quell'attributo è univoco per tutte le istante della classe
	
	Persona(String nome, String cognome) {
		
//		this è un riferimento all’istanza corrente della classe
//		Qui this serve per distinguere:
//			this.nome → attributo della classe
//			nome → parametro del metodo
		this.nome = nome;
		this.cognome = cognome;
		
		// static: quell'attributo è univoco per tutte le istante della classe
		// static si può usare anche per i metodi
//		numeroPersone++;
//		System.out.println(numeroPersone); //in console vedremo n numeri in base alle persone create
//										   // Es. 3 persone, in console vedremo 1 2 3
	}
	
	public String toString() {
		String stringa = this.nome + "\n" + this.cognome;
		return stringa;
	}
	
	/*
	 * Ep 28- Passare oggetti come parametri di metodi
	 * 
	 */
	void saluta() {
	    System.out.println("Ciao!");
	}
//	
//	void mandaAQuelPaese(Persona personaDaSalutare) {
//	    System.out.println(personaDaSalutare.nome + " detto da " + this.nome + " ma vaffanculo va!");
//	}
	
	/*
	 * Ep 29- finale e static keyword
	 * 
	 * final
	 * static
	 */
//	static void mostraNumPersone() {
//    System.out.println("Mostra il numero di persone: " + numeroPersone);
//	}

}
