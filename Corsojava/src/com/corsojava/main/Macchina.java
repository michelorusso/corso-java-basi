package com.corsojava.main;

/*
 * Ep 31- Classi Astratte
 * 
 * Classi astratte:
 * Una classe astratta (es. Veicolo) non può essere istanziata direttamente,
 * ma serve come base comune per altre classi (es. Macchina, Bicicletta).
 *
 * Può contenere:
 * - metodi concreti (con implementazione)
 * - metodi astratti (senza implementazione)
 *
 * Le classi figlie sono obbligate a implementare i metodi astratti,
 * definendo il comportamento specifico.
 */
public class Macchina extends Veicolo {

	@Override
	void muovi() {
		System.out.println("Metti in moto e parti...");
		
	}

	@Override
	void frena() {
		// TODO Auto-generated method stub
		System.out.println("Premi il pedale freno");
	}

}
