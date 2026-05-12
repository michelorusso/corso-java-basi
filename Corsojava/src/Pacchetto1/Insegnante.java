package Pacchetto1;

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