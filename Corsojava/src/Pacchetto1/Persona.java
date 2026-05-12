package Pacchetto1;

public class Persona {
	
	private String nome;
	private String cognome;
	
	Persona(String nome, String cognome) {
		
		this.nome = nome;
		this.cognome = cognome;
	}
	
	/*
	 * Ep 34- Copiare oggetti
	 * 
	 * tramite costruttore
	 * 
	 */
	Persona(Persona persona) {
		this.copy(persona);
	}
	
	 //getter
	public String getNome() {
		return nome;
	}
	
	//getter
	public String getCognome() {
		return cognome; 
	}
	
	//setter
	public void setNome(String newNome) {
		this.nome = newNome;
	}
	
	//setter
	public void setCognome(String newCognome) {
		this.cognome = newCognome;
	}
	
	// Copia i valori di un oggetto Persona dentro l'oggetto corrente.
	// I due oggetti restano separati in memoria: modificare uno non modifica l'altro.
	public void copy(Persona persona) {
		this.setNome(persona.getNome());
		this.setCognome(persona.getCognome());
	}

	void saluta() {
	    System.out.println("Ciao!");
	}
	
}
