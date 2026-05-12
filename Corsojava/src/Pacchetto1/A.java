package Pacchetto1;
import Pacchetto2.*;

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

public class A {

	protected String cognome = "Bianchi"; //protected
	private String cielo = "Azzurro"; //private
	
}
