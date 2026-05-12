package com.corsojava.main;

public class Pizza {
	
	String impasto;
	String salsa;
	String formaggio;
	String extra;
	String extra2;
	
	Pizza(String impasto, String salsa, String formaggio, String extra) {
		
		this.impasto = impasto;
		this.salsa = salsa;
		this.formaggio = formaggio;
		this.extra = extra;
		
		System.out.println("Ingredienti: " + impasto + ", " + salsa + ", " + formaggio + ", " + extra);
	}
	
	Pizza(String impasto) {
		
		this.impasto = impasto;
		System.out.println("Ingredienti: " + impasto);
		
	}
	
	Pizza(String impasto, String salsa) {
		
		this.impasto = impasto;
		this.salsa = salsa;
		
		System.out.println("Ingredienti: " + impasto + ", " + salsa);
		
	}
	
	Pizza(String impasto, String salsa, String formaggio) {
		
		this.impasto = impasto;
		this.salsa = salsa;
		this.formaggio = formaggio;
		
		System.out.println("Ingredienti: " + impasto + ", " + salsa + ", " + formaggio);
		
	}
	
	Pizza(String impasto, String salsa, String formaggio, String extra, String extra2) {
		
		this.impasto = impasto;
		this.salsa = salsa;
		this.formaggio = formaggio;
		this.extra = extra;
		this.extra2 = extra2;
		
		System.out.println("Ingredienti: " + impasto + ", " + salsa + ", " + formaggio + ", " + extra + ", " + extra2);
	}
}
