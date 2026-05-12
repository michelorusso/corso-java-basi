package Pacchetto1;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.InputMismatchException;
import java.util.Iterator;
import java.util.Scanner;

import Pacchetto2.*;

public class Main {
	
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
	
//	public static void lezione32(String[] args) {
//		B prova = new B();
//		B colore = new B();
//		A cognome = new A();
//		A cielo = new A();
//		
////		System.out.println(prova.nome); //  default: qui non possiamo usare la subclass
//		System.out.println(colore.colore); //public
//		System.out.println(cognome.cognome); //protected
//		
////		System.out.println(cognome.cielo);  //private: nascosto perchè fa solo parte di A
//		
//	}
	
	/*
	 * Ep 33- Icapsulamento
	 * 
	 * Processo in cui nascondiamo attributi di una classe all'esterno mettendoli private,
	 * diventano accessibili solo tramite dei metodi (getters/setters)
	 * 
	 * cramo classe persona
	 * add attributi private
	 * definiamo getters e setters
	 * 
	 */
	
//	public static void lezione33(String[] args) {
//
//		Persona persona = new Persona("Luca", "Bianchi");
//		System.out.println(persona.getNome());
//		
//		persona.setNome("Andò");
//		System.out.println(persona.getNome());
//		
//	}
	
	/*
	 * Ep 34- Copiare oggetti
	 * 
	 * tramite metodo
	 * tramite costruttore
	 * 
	 */
	
//	public static void lezione34(String[] args) {
//
//		Persona persona1 = new Persona("Luca", "Bianchi");
//		Persona persona2 = new Persona(persona1);
//		
////		persona2 = persona1;
//		
//		// Copia i valori di un oggetto Persona dentro l'oggetto corrente.
//		// I due oggetti restano separati in memoria: modificare uno non modifica l'altro.
//		persona2.copy(persona1);
//		
////		persona1.setNome("Ciao");
//		
//		System.out.println(persona1);
//		System.out.println(persona2);
//		System.out.println(persona1.getNome());
//		System.out.println(persona2.getNome());
//	}
	
	/*
	 * Ep 35- Interfacce
	 * 
	 * Significa: una classe che implementa quell’interfaccia promette di avere certi metodi.
	 * 
	 */
	
//	public static void lezione35(String[] args) {
//
//		Leone leone = new Leone();
//		Gazzella gazzella = new Gazzella();
//		Pesce pesce = new Pesce();
//		
//		leone.caccia();
//		gazzella.scappa();
//		
//		pesce.caccia();
//        pesce.scappa();
//		
//	}
	
	/*
	 * Ep 36 - Polimorfismo:
	 * permette a oggetti di classi diverse di essere trattati
	 * tramite un tipo comune, come una classe padre o un'interfaccia.
	 *
	 * Lo stesso metodo può comportarsi in modo diverso
	 * in base all'oggetto reale che lo implementa.
	 */
	
//	public static void lezione36(String[] args) {
//
//		Studente studente1 = new Studente("Marco", "Rossi", "Storia");
//		Insegnante insegnante1 = new Insegnante("Linda", "Tanda", "Storia");
//		 	
//		//
//		Persona[] classe = {studente1, insegnante1};
//		
//		for(Persona persona: classe) {
//			persona.saluta();
//		}
//		
//	}
	
	/*
	 * Ep 37 - Exception Handling
	 *
	 * L'exception handling permette di gestire gli errori a runtime
	 * senza far bloccare improvvisamente il programma.
	 *
	 * try:
	 * contiene il codice che potrebbe generare un'eccezione.
	 *
	 * catch:
	 * cattura l'eccezione e permette di gestirla.
	 *
	 * finally:
	 * viene eseguito sempre, sia in caso di errore sia senza errore.
	 *
	 * Esempi:
	 * ArithmeticException -> errore matematico, come divisione per zero.
	 * InputMismatchException -> input di tipo diverso da quello atteso.
	 */
	
//	public static void lezione37(String[] args) {
//
//		Scanner scanner = new Scanner(System.in); //qui apriamo lo scanner
//		
//		try {
//			System.out.println("Inserisci un numero");
//			int x = scanner.nextInt();
//			
//			System.out.println("Inserire il secondo numero");
//			int y = scanner.nextInt();
//			
//			int result = x/y;
//			System.out.println("Risultato : " + result);
//		} catch(ArithmeticException e) {
//			System.out.println("non puoi dividere per zero");
//		} catch(InputMismatchException e) {
//			System.out.println("non puoi inserire lettere");
//		} catch(Exception e) {
//			System.out.println("Problemi in corso");
//		} finally {
//			System.out.println("Vai a dormire che è tardi");
//			scanner.close(); //qui lo chiudiamo altrimenti lasciamo aperto 
//		}
//		
//	}
	
	/*
	 * Java 38 - Lavorare con i file
	 *
	 * verificare se file esiste nel progetto o nel computer
	 * getPath, getAbsolutePath, isFile
	 * eliminare file
	 * scrivere in un file con filewriter: write e append
	 * leggere un file con filereader
	 */
	
//	public static void lezione38(String[] args) {
//
////		File file = new File("prova.txt");
////		
//		//qui vediamo se il file esiste.. molto easy
////		if(file.exists()) {
////			System.out.println("il file esiste");
////			System.out.println(file.getPath());
////			System.out.println(file.getAbsolutePath());
////			System.out.println(file.isFile());
////			file.delete();
////		} else {
////			System.out.println("Il file non esiste");
////		}
//		
//		//qui andiamo a creare e scrivre un file
////		try {
////			FileWriter writer = new FileWriter("prova.txt");
////			writer.write("Ciao sono Giabbio \n Sto facendo il corso di java \n a te!");
////			writer.append("\n Bellissimo file"); // append: aggiunge una riga
////			writer.close(); // così chiudiamo il file
////		} catch (IOException e) {
//////			e.printStackTrace(); stampa in console tutta la traccia dell’errore, 
//////			cioè ti fa vedere:
//////				che eccezione è successa;
//////				il messaggio dell’errore;
//////				in quale file/classe/metodo è avvenuta;
//////				a quale riga del codice.
////			e.printStackTrace();
////		}
//		
//		try { //prova ad aprire il file. Se il file non esiste, Java lancia un errore: FileNotFoundException
//			//crea un oggetto FileReader che serve per leggere il contenuto del file prova.txt.
//			// Stiamo dicendo "Apri il file prova.txt, perché voglio leggerlo"
//			FileReader reader = new FileReader("prova.txt");
//			int data = reader.read(); //inizi a leggere il file un carattere alla volta.
//			
//			while(data != -1) { // se non è vuoto
//				System.out.print((char)data); //me lo stampa
//				data = reader.read();
//			}
//
//		} catch (FileNotFoundException e) {
//			e.printStackTrace();
//		} catch (IOException e) {
//			e.printStackTrace();
//		}
//	
//	}
	
	/*
	 * Java 39 - Casting
	 *
	 * Il casting è quel processo che modifica un tipo di dato.
	 *
	 * Implicito: automatico quando passiamo ad un tipo più ampio
	 * Esempio: int -> double, float -> double
	 *
	 * Esplicito: manuale quando passiamo ad un tipo più ristretto
	 */

//	static public void lezione39(String[] args) {
//		
//		//implicito
//		double x = 9;
//		float y = 9.5f;
//		
//		//esplicito
//		int z = (int) 9.5;
//		
//		
//		//Il cast è consigliato solo quando serve davvero convertire un tipo  
//		// in un altro e sei sicuro che la conversione abbia senso.
//		System.out.println(x);
//		System.out.println(y);
//		
//		System.out.println(z);
//		
//		//il casting si usa anche con le classi, soprattutto quando c’è ereditarietà.
//		
//	}
	
	/*
	 * Java 40 - Data e ora
	 * 
	 * data, ora, data e ora
	 * formatDate
	 *
	 */

//	static public void lezione40(String[] args) {
//		
//		LocalDate date = LocalDate.now();
//		LocalDateTime dateTime = LocalDateTime.now();
//		LocalTime dateHour = LocalTime.now();
//		
//		//formattare la data
//		DateTimeFormatter formatDate = DateTimeFormatter.ofPattern("dd/MM/yyyy");
//		DateTimeFormatter formatDate2 = DateTimeFormatter.ofPattern("dd/MMM/yyyy");
//		DateTimeFormatter formatDate3 = DateTimeFormatter.ofPattern("EEEE, dd MMM yyyy");
//		
//		
//		System.out.println(date); //2026-05-08
//		System.out.println(dateTime); //2026-05-08T11:48:16.560005100
//		System.out.println(dateHour); //11:48:16.560005100
//		
//		System.out.println(dateTime.format(formatDate)); // 08/05/2026
//		System.out.println(dateTime.format(formatDate2)); // 08/mag/2026
//		System.out.println(dateTime.format(formatDate3)); // venerdì, 08 mag 2026
//		
//	}
	
	/*
	 * Java 41 - HashMap
	 * 
	 * Una HashMap è una struttura dati che salva elementi
	 * tramite coppie chiave - valore.
	 * 
	 * Ogni valore è associato a una chiave unica.
	 * 
	 * Esempio:
	 * "nome" -> "Michele"
	 * "età"  -> 30
	 * 
	 * A differenza di un ArrayList, dove accediamo agli elementi
	 * tramite indice, in una HashMap accediamo ai valori tramite chiave.
	 * 
	 * Operazioni principali:
	 * - creare una HashMap
	 * - aggiungere elementi
	 * - accedere agli elementi
	 * - rimuovere un elemento
	 * - pulire tutta la HashMap
	 *
	 */
	
//	public static void lezione41(String[] args) {
//
//        // Creo una HashMap con chiavi String e valori String
//        HashMap<String, String> capitali = new HashMap<>();
//
//        // Aggiungo elementi
//        capitali.put("Italia", "Roma");
//        capitali.put("Francia", "Parigi");
//        capitali.put("Spagna", "Madrid");
//
//        System.out.println("HashMap iniziale: " + capitali);
//
//        // Accedo a un elemento tramite chiave
//        System.out.println("Capitale dell'Italia: " + capitali.get("Italia"));
//
//        // Modifico un valore
//        capitali.put("Italia", "Milano");
//        System.out.println("Dopo modifica: " + capitali);
//
//        // Rimuovo un elemento
//        capitali.remove("Francia");
//        System.out.println("Dopo rimozione: " + capitali);
//
//        // Pulisco tutta la HashMap
//        capitali.clear();
//        System.out.println("Dopo clear: " + capitali);
//    }
	
	/*
	 * Java 42 - Iteratori
	 * 
	 * Un Iterator è un oggetto che permette di scorrere
	 * gli elementi di una collezione, come un ArrayList.
	 * 
	 * Serve per:
	 * - leggere gli elementi uno alla volta
	 * - controllare se ci sono ancora elementi
	 * - rimuovere elementi durante il ciclo in modo sicuro
	 * 
	 * Metodi principali:
	 * - hasNext() -> controlla se esiste un elemento successivo
	 * - next() -> restituisce l'elemento successivo
	 * - remove() -> rimuove l'elemento appena letto
	 */
	
	public static void main(String[] args) {

	        ArrayList<String> nomi = new ArrayList<>();

	        nomi.add("Michele");
	        nomi.add("Luca");
	        nomi.add("Marco");

	        Iterator<String> it = nomi.iterator();
	        
//	        System.out.println(it.next());

	        while (it.hasNext()) {
	            String nome = it.next();
	            if(nome == "Luca") {
	            	it.remove();	
	            }
	        }
	        System.out.println(nomi);
	    }
	
}
