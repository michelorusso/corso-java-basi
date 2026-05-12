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

public class B{
//	                                              class   package   subclass   world
	String nome = "Luca"; 	           //default:  sì      sì        no         no
	public String colore = "Rosso";    //public :  sì      sì        sì         sì
	
	public static void main(String[] args) {
		A cognome = new A();
		

//		System.out.println(cognome.cognome); //private: qui non posso
	}
	
}
