package Pacchetto1;

/*
 * Ep 35- Interfacce
 * 
 * Significa: una classe che implementa quell’interfaccia promette di avere certi metodi.
 * 
 */

public class Pesce implements Preda, Predatore {
	
//	short weight;
//	
//	public Pesce(short weight) {
//        this.weight = weight;
//    }

	@Override
	public void caccia() {
		// TODO Auto-generated method stub
			System.out.println("Il pesce parte all'attacco");
		
	}

	@Override
	public void scappa() {
		// TODO Auto-generated method stub
			System.out.println("Il pesce scappa");
	}
	
	

}
