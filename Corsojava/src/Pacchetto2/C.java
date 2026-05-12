package Pacchetto2;
import Pacchetto1.*;

/*
 * Ep 32- Classi Astratte
 * 
 * i modificatori di accesso servono per aggiungere un livello di sicurezza aggiuntivo
 * creare 2 package con 2 classi
 * 
 * Access modifiers:
 *               class   package   subclass   world
 * public         sì      sì        sì         sì
 * protected      sì      sì        sì         no
 * default        sì      sì        no         no
 * private        sì      no        no         no
 */

public class C extends A {
	
	public static void main(String[] args) {
		B prova = new B();
		B colore = new B();
		C cognome = new C(); // protected: qui possiamo utilizzare l'attributo visto che estende A
							 // solo se viene esteso
		
		System.out.println(prova.nome); //defult
		System.out.println(colore.colore); //public
		System.out.println(cognome.cognome); //protected
	}
	

}
