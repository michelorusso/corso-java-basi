package com.corsojava.main;
import java.util.Scanner;
import java.util.List;
import java.util.ArrayList;
import java.util.Arrays;

public class Main {

	/* 
	 * Ep 01-02-03 - Intoduzione a Java
	*/
//	public static void introduzione(String[] args) {
//		// TODO Auto-generated method stub
//		System.out.print("ciao 1 \n"); //print senza \n non manda a capo il tesot
//		System.out.print("ciao 2 \n");
//		
//		
//		// commento (shorcut ctrl + /)
//		System.out.println("ciao 3 \n"); //println manda a capo anche senza \n
//		System.out.println("ciao 4 ");
//	}
	
	
	/* 
	 * Ep 04: Le variabili
	 * 
	 * La variabile:
	 * associazione tra un identificatore (nome)
	 * e una locazione di memoria, il cui contenuto può essere 
	 * letto e modificato durante l’esecuzione di un programma.
	 * 
	 * - dichiarazione, assegnazione, inizializzazione
	*/
	
//	public static void lezione4(String[] args) {
//		int x; // dichiarazione
//		x = 45; // assegnazione
//		
//		int y = 34; //inizializzazione
//		String w = "Ciao";
//		double z = 9.23;
//		
//		String nome;
//		nome = "Gino";
//	}
	
	/* 
	 * Ep 05: Tipi di dati
	 * 
	 * boolean → true / false - 1bit
	 * byte → 8 bit (min: -128 |max: 127)
	 * (Stai pensando: “8 bit = 256 valori → quindi da 0 a 255”
	 * Questo è vero solo se i numeri sono unsigned (senza segno)
	 * Ma in Java gli interi sono signed.
	 * p.s un bit viene usato per il segno.)
	 * short → 16 bit (min: -32.768 |max: 32.767)
	 * int → 32 bit (min: -2.147.483.648 |max: 2.147.483.647)
	 * long → 64 bit (min: -9.22e18 |max: 9.22e18 "9 quintilioni")
	 * float → 32 bit (decimali, meno preciso)
	 * double → 64 bit (decimali, più preciso)
	 * char → 16 bit → singolo carattere Unicode
	 * 
	*/

//	public static void lezione5(String[] args) {
//		
//		//primitive
//		boolean ilBoolean = true;
//		
//		byte ilByte = 127;
//		byte ilMenoByte = -128;
//		short loShort = 32767;
//		int ilInt = 2_147_483_647;
//		long ilLong = 1_000_000_000_000_000_000L;
//		
//		float ilFLoat = 1.234567F;
//		double ilDouble = 12.324234;
//		
//		char ilChar = 'A'; //per il char si devono usare '' e non ""
//		
//		//reference (dati più complessi)
//		String laString = "ABCDEFG";
//	}
	
	/*
	 * Ep: 06 - User Input
	 * 
	 * importare java.util.Scanner
	 * creare oggetti scanner
	 * creare domande per utente
	 */
	
//	public static void lezione6(String[] args) {
//		Scanner scanner = new Scanner(System.in);
//		
//		System.out.println("Qual'è il tuo nome?");
//		String nome = scanner.nextLine();
//		
//		System.out.println("Qual'è il tuo cognome?");
//		String cognome = scanner.nextLine();
//		
//		System.out.println("Qual'è il tuo età?");
//		int eta = scanner.nextInt(); //non facendo una nuova riga nextInt non sposta il cursore accanto
//		scanner.nextLine(); //usiamo questo per aggirare nextInt;
//		
//		System.out.println("In che città vivi?");
//		String citta = scanner.nextLine();
//		
//		System.out.println("Ciao " + nome + " " + cognome);
//		System.out.println("Hai " + eta + " anni");
//		System.out.println("Vivi a " + citta);
//	}
	
	/*
	 * Ep 07 - Operazioni aritmatice
	 * 
	 * operatori aritmetici: + - / * %
	 * shorthand
	 * incremento e decremento
	 * esempi di esressioni
	 * 
	 */
//	public static void lezione7(String[] args) {
//		
//		int x = 10;
////		x += 3; //shorthand
//		x++; //incremento
//		x--; //decremento
//		
//		int y = 3;
//		int z = 9;
//		int risultato = ((y + x) * z + (3 - y)) * 0; // per le espressioni si usano solo le ()s
//		
////		int y = 4;
////		int z = x % y;
//		
//		System.out.println(risultato);
//		
//	}
	
	
	/*
	 * Ep 8: Math class
	 * metodi: abs, min, max, pow, sqrt
	 * attributi: PI
	 */
//	public static void lezione8(String[] args) {
//		
//		System.out.println(Math.abs(-55)); // prende il valore e toglie il segno
//		System.out.println(Math.min(3, 42)); // prende il minimo tra due valori
//		System.out.println(Math.pow(5, 3)); // potenza
//		System.out.println(Math.sqrt(25)); // radice quadrata "square root"
//		System.out.println(Math.PI); // PI greco 3.1415926.
//		
//	}
	
	
	/*
	 * Ep 9: Operatori di comparazione
	 * Operatori:
	 * < >= > <= == !=
	 */
//	public static void lezione9(String[] args) {
//		int x = 10;
//		int y = 21;
//		
//		boolean risultato = 3 == 10;
//		System.out.println(risultato);
//			
//	}
	
	/*
	 * Ep 10: Operatori logici
	 * 
	 * operatori AND - OR - NOT
	 */
//	public static void main(String[] args) {
//        int eta = 20;
//        boolean haPatente = true;
//
//        // AND (&&) → entrambe devono essere vere
//        if (eta >= 18 && haPatente) {
//            System.out.println("Puoi guidare");
//        }
//
//        // OR (||) → basta una vera
//        if (eta >= 18 || haPatente) {
//            System.out.println("Hai almeno un requisito");
//        }
//
//        // NOT (!) → nega il valore
//        if (!haPatente) {
//            System.out.println("Non hai la patente");
//        }
//    }
	
	
	/*
	 * Ep: 11: Condizioni con IF
	 * 
	 * IF - ELSE - ELSE IF
	 * IF annidati
	 * ternary operator
	 */
//    public static void lezione11(String[] args) {
//        Scanner scanner = new Scanner(System.in);
//
//        System.out.println("Hai aperto whatsapp? (si/no)");
//        String risposta = scanner.nextLine();
//
//        if ("si".equalsIgnoreCase(risposta)) {
//            System.out.println("Sei online");
//        } else if ("no".equalsIgnoreCase(risposta)) {
//            System.out.println("Sei offline");
//        } else {
//            System.out.println("Risposta non valida");
//        }
//        
////        TERNARIO
////        String risposta = "si";
////
////        String stato = "si".equalsIgnoreCase(risposta)
////                ? "Sei online"
////                : "Sei offline";
////
////        System.out.println(stato);
//    }
	
	/*
	 * Ep: 12: Switch
	 * 
	 */
	
//	public static void lezione12(String[] args) {
//		Scanner scanner = new Scanner(System.in);
//		
//		System.out.println("Come ti chiami?");
//		String risposta = scanner.nextLine();
//		 
//		switch(risposta) {
//		case "Luca":
//			 System.out.println("Ciao Luca");
//		 	break;
//		case "Michele":
//			 System.out.println("Ciao Michele");
//		 	break;
//		case "Tiziano":
//			 System.out.println("Ciao Tizio");
//		 	break;
//		case "Andrea":
//			 System.out.println("Ciao Andre");
//		 	break;
//		case "Edoardo":
//			 System.out.println("Ciao Edo");
//		 	break;
//		 default: 
//			 System.out.println("Ciao scemo");
//		}
//		
//	}
	
	/*
	 * Ep: 13: Ciclo While
	 * 
	 * Cos'è un ciclo
	 * A cosa serve un ciclo
	 * Ciclo While
	 * Ciclo Do while
	 */
	
//	public static void lezione13(String[] args) {
//		
//		int i = 0;
//		//WHILE
//		while(i < 0) {
//			System.out.println("while " + i);
//			i++;
//		}
//		
//		//DO WHILE
//		do {
//			System.out.println("do while " + i);
//			i++;
//		}while(i < 0);
//		
//		
//	}
	
	/*
	 * Ep: 14: Ciclo FOR
	 * 
	 * Ciclo for
	 * for annidati
	 * versione enhanced/foreach
	 * break e continue
	 * 
	 */
	
//	public static void lezione14(String[] args) {
//	
//		// FOR
//		for(int i = 1; i <= 5; i++) {
//			System.out.println(i);
//		}
//		
//		//FOR ANNIDATI
//		for (int i = 1; i <= 3; i++) {
//		    for (int j = 1; j <= 3; j++) {
//		        System.out.println("i: " + i + " j: " + j);
//		    }
//		}
//		
//		//FOREACH
//		int[] numeri = {10, 20, 30};
//
//		for (int numero : numeri) {
//		    System.out.println(numero);
//		}
//		
//		// CONTINUE - BREAK
//		for(int i = 0; i < 10; i++) {
//			if( i == 4) {
//				continue;
//			}
//			System.out.println(i);
//		}	
//	}
	
	/*
	 * Ep: 15 - Array
	 * 
	 */
//	    public static void lezione15(String[] args) {
//
//	        int[] numeri = {1, 2, 3, 4};
//
//	        // modifica
//	        numeri[2] = 99;
//
//	        // stampa
//	        System.out.println(Arrays.toString(numeri));
//
//	        // for
//	        for (int i = 0; i < numeri.length; i++) {
//	            System.out.println("Indice " + i + ": " + numeri[i]);
//	        }
//
//	        // foreach
//	        for (int n : numeri) {
//	            System.out.println("Valore: " + n);
//	        }
//	    }
	
	/*
	 * Ep: 16 - Array 2D o multidimensionali
	 * Sono array di array
	 * Creare un array 2D
	 * 
	 */
//	public static void lezione16(String[] args) {
//		
////		String[][] classi = new String[3][3];
////		
////		classi[0][0] = "Arale";
////		classi[0][1] = "Silvio";
////		classi[0][2] = "Hinata";
////		
////		classi[1][0] = "Tiziano";
////		classi[1][1] = "Patel";
////		classi[1][2] = "Abdul";
////		
////		classi[2][0] = "Sydney";
////		classi[2][1] = "Raphael";
////		classi[2][2] = "Goku";
//		
//		String[][] classi = {
//				{//colonna: 1      2       3
//						"Gino", "Pino", "Lino" //riga 1
//				},
//				{
//						"Timo", "Dino", "Bino" //riga 2
//				},
//				{
//						"Limo", "Cimo", "Simo" //riga 3
//				},
//				
//		};
//		
//		for(int classe = 0; classe < classi.length; classe++) {
//			System.out.println();
//			for(int studente = 0; studente < classi[classe].length; studente++) {
//				System.out.print(classi[classe][studente] + " ");
//			}
//		}
//		
//		for(String[] classe: classi) {
//			System.out.println();
//			for(String studente: classe) {
//				System.out.print(studente + " ");
//			}
//		}
//		
//	}
	/*
	 * Ep: 17 - Metodi stringhr
	 * 
	 * equal, quealsIgnoreCase, length, charAt
	 * indexOf, isEmpty, toUpperCase, toLowerCase
	 * trim, replace
	 * 
	 */
//	public static void lezione17(String[] args) {
//		
//		String nome = "Leonardo";
////		boolean risultato = nome.equals("leonardo"); //false
//		boolean risultato = nome.equals("leonardo"); //true
//		
//		int resultLength = nome.length();
//		
//		char result = nome.charAt(7); // o di Leonard"o"
//		int indexResult = nome.indexOf("a");
//	
//		boolean resultEmpty = nome.isEmpty();
//		
//		String upper = nome.toUpperCase();
//		String lower = nome.toLowerCase();	
//		
//		String trim = nome.trim();
//		String replace = nome.replace("L", "C");
//		
//		System.out.println(risultato);
//		System.out.println(resultLength);	
//		System.out.println(result);	
//		System.out.println(indexResult);	
//		System.out.println(resultEmpty);
//		System.out.println(upper);	
//		System.out.println(lower);	
//		System.out.println(trim);
//		System.out.println(replace);
//	}
	
	/*
	 * Ep: 18 - wrapper class
	 * 
	 * permettono di utilizzare dati primitivi come reference
	 * boolean -> Boolean
	 * char -> Character
	 * int -> Integer
	 * double -> Double
	 * 
	 */
//	public static void lezione18(String[] args) {
//		
//		Boolean vero = true;
//		Character carattere = 'A';
//		Integer intero = 5;
//		Double virgola = 5.23;
//		
//		String stringa = "bel corso";
//		
//		boolean a = true;
//		char b = 'A';
//		int c = 5;
//		double d = 5.23;
//		
//		if(carattere == b) {
//			System.out.println("prova");
//		}
//		
//	}
	
	/*
	 * Ep: 19 - Arraylist
	 * 
	 * sono array ridimensionabili, accettano però solo reference
	 * 
	 */
//	public static void lezione19(String[] args) {
//		
////		ArrayList<String> persone = new ArrayList<String>();
//////		ArrayList<Integer> numero = new ArrayList<Integer>();
////		
////		persone.add("Luca");
////		persone.add("Anna");
////		persone.add("Kabib"); //add: aggiunge elementi
////		
////		persone.set(0, "Tangela"); //set: modifica inserendo l'indice e la modifica
////		persone.remove(0); //remove: rimuove uno specifico elemento
////		persone.clear(); // clear: pulisce tutto
////		
////		for(int i = 0; i < persone.size(); i++) {	 //size: indica la lunghezza		
////			System.out.println(persone.get(i));
////		}
//		
//		// ArrayList 2D
//		
//		ArrayList<ArrayList<String>> classi = new ArrayList();
//		
//		ArrayList<String> classe1 = new ArrayList<String>();
//		classe1.add("Luca");
//		classe1.add("Anna");
//		
//		ArrayList<String> classe2 = new ArrayList<String>();
//		classe2.add("Tom");
//		classe2.add("Sofy");
//		
//		classi.add(classe1);
//		classi.add(classe2);
//		
//		for(int i = 0; i < classi.size(); i++) {
//			System.out.println();
//			for(int j = 0; j < classi.get(i).size(); j++) {
//				System.out.print(classi.get(i).get(j) + " ");
//			}
//		}
//	}
	
	/*
	 * Ep 20 - MEtodi
	 * 
	 * Cosa sono i metodi/funzioni
	 * Creiamo un semplice metodo void
	 * Parametri dei metodi
	 * il return
	 * 
	 */
	
//	VOID MAIN
//	public static void lezione20(String[] args) {
//		
//		cucinaPranzo("carne"); 
//		cucinaPranzo("pasta"); 
//		
//		int totaleSpeso = addizione(2,2);
//		System.out.println(totaleSpeso);
//	}
//	
//	//VOID
//	static void cucinaPranzo(String cibo)  {
//		System.out.println("sto cucinando " + cibo);
//	}
//	
//	//RETURN
//	static int addizione(int a, int b)  {
//		int risultato = a + b;
//		
//		return risultato;
//	}
	
	/*
	 * Ep 21 -  OverloadMethods
	 * è un meccanismo di polimorfismo statico 
	 * che consente di definire più metodi con lo stesso nome,
	 * ma con parametri diversi.
	 */
//
//	public static void lezione21(String[] args) {
//		int doppioInt = addizione(2,3);
//		int triploInt = addizione(2,3,4);
//		double doppioDouble = addizione(2.3, 3.5);
//	}
//	
//	static int addizione(int a, int b)  {
//		int risultato = a + b;
//		return risultato;
//	}
//	
//	static int addizione(int a, int b, int c)  {
//		int risultato = a + b + c;
//		return risultato;
//	}
//	
//	static double addizione(double a, double b)  {
//		double risultato = a + b;
//		return risultato;
//	}
	
	/*
	 * Ep 22 - Introduzione ObjectOrientedProgramming "OOP"
	 * Cos'è la programmazione ad oggetti
	 * classi, metodi, attributi
	 * cosa sono gli oggetti e le istanze di classe
	 * usare attributi e metodi
	 */
	
//	public static void lezione22(String[] args) {
//	
//		Persona persona1 = new Persona();
//		Persona persona2 = new Persona();
//		
//		persona1.saluta();
//		persona1.cammina();
//		
//		System.out.println(persona1.cognome);
//		System.out.println(persona2.cognome);
//		
//	} 
	
	/*
	 * Ep 23 - Costruttore
	 */
	
//	public static void lezione23(String[] args) {
//	
//		Persona persona1 = new Persona("Luca", "Rossi", 32, "Nero");
//		Persona persona2 = new Persona("Gino", "Paoli", 33, "Giallo");
//		
//		System.out.println(persona1.nome);
//		System.out.println(persona2.nome);
//		
//		
//	}
	
	/*
	 * Ep 24 - Scope
	 * 
	 * è l’area del codice in cui una variabile (o funzione) è visibile e utilizzabile. 
	 * Fuori da quell’area, per il programma non esiste.
	 * 
	 * Global scope: Variabili dichiarate fuori da tutto.
	 * Function scope: Valido solo dentro una funzione.
	 * Block scope: Valido dentro {} (if, for, while…).
	 * 
	 */
	
//	public static void lezione24(String[] args) {
//		
//		Persona persona1 = new Persona("Luca", "Rossi", 32, "Nero");
////		
//	}
	
	/*
	 * Ep 25- Overloaded Contructors
	 * 
	 */
	
//	public static void lezione25(String[] args) {
//		
//		Pizza pizza1 = new Pizza("integrale", "pomodoro", "mozzarella", "anasas", "gino");
//
//	}
	
	
	/*
	 * Ep 26- metodo toString
	 * 
	 */
	
//	public static void lezione26(String[] args) {
//		
//		Persona persona = new Persona("Luca", "Rossi", 25, "rosso");
//		
//		System.out.println(persona);
//
//	}
	
	/*
	 * Ep 27- array di oggetti
	 * 
	 */
	
//	public static void lezione27(String[] args) {
//		
////		Persona[] persone = new Persona[3]; //metodo1
//		
////		Persona persona1 = new Persona("Luca", "Rossi", 25, "rosso");
////		Persona persona2 = new Persona("Tizo", "Gialli", 24, "nero");
////		Persona persona3 = new Persona("Anna", "Verdi", 22, "blu");
//		
////		Persona[] persone = {persona1, persona2, persona3}; //metodo2
//		
////		persone[0] = persona1; //metodo1
////		persone[1] = persona2; //metodo1
////		persone[2] = persona3; //metodo1
//		
//		// metodo avanzato... usare List 
//		//caso 1: lista immutabile (non modificabile)
////		List<Persona> persone = List.of(
////			    new Persona("Luca", "Rossi", 25, "rosso"),
////			    new Persona("Tizio", "Gialli", 24, "nero"),
////			    new Persona("Anna", "Verdi", 22, "blu")
////			);
//	
//		//caso 3: lista mutabile (modificabile)
//		List<Persona> persone = new ArrayList<>(List.of(
//			    new Persona("Luca", "Rossi", 25, "rosso"),
//			    new Persona("Tizio", "Gialli", 24, "nero"),
//			    new Persona("Anna", "Verdi", 22, "blu")
//			));
//		
//		persone.add(new Persona("Mario", "Bianchi", 30, "verde"));
//		 
//		System.out.println(persone.get(3));
//
//	}
	
	
	/*
	 * Ep 28- Passare oggetti come parametri di metodi
	 * 
	 */
//	public static void lezione28(String[] args) {
//		
//		Persona persona1 = new Persona("Luca", "Ginetti", 50, "grigio");
//		Persona persona2 = new Persona("Matteo", "Rubini", 50, "verde caccola");
//		
//		persona1.saluta(persona2);
//		persona2.mandaAQuelPaese(persona1);
//		
//	}
	
	/*
	 * Ep 29- finale e static keyword
	 * 
	 * final
	 * static
	 */
	
//	public static void lezione29(String[] args) {
//		
//		//final: indica una variabile che non può essere 
//		//        modificata nel corso del programma
//		
////		final int prova = 5; 
////		prova = 10; //The final local variable prova cannot be assigned. 
////					//It must be blank and not using a compound assignment
////		System.out.println(prova);
//		
//		// static: quell'attributo è univoco per tutte le istante della classe
//		Persona persona1 = new Persona("Luca", "Ginetti");
//		Persona persona2 = new Persona("Matteo", "Rubini");
//		Persona persona3 = new Persona("TTTT", "cccc");
//
////		System.out.println(persona1);
//		Persona.mostraNumPersone();
//	} 
	
	/*
	 * Ep 30- Ereditarietà/Inheritance
	 * 
	 * è quel meccanismo che permette ad una classe di derivare da un altra classe metodi e attributi
	 * creiamo classi figlie: Studente e Insegnante
	 * metodi e attributi aggiuntivi
	 * overriding dei metodi
	 * costruttore classi figlie e super keyword
	 * 
	 */
//	public static void lezione30(String[] args) {
//	
//		Persona persona1 = new Persona("Luca", "Rossi");
//		persona1.saluta();
//		
//		Studente studente1 = new Studente("Matteo", "Bianchi", "Math");
////		studente1.saluta();
////		studente1.studia(); 
//		// con studente non posso prende insegna
//		System.out.println(studente1.materiaPreferita);
//		
//		Insegnante insegnate1 = new Insegnante("Timo", "Salvio", "Italiano");
////		insegnate1.saluta();
////		insegnate1.insegna();
//		System.out.println(insegnate1.materiaInsegnate);
//	} 
	
	/*
	 * Ep 31- Classi Astratte
	 * 
	 * creare classi astratta veicoo
	 * creare classi figlie macchina e bicicletta
	 * metodi astratti
	 * 
	 */
//	public static void main(String[] args) {
//		
//		Macchina macchina = new Macchina();
//		Bicicletta bici = new Bicicletta();
//		macchina.muovi();
//		macchina.frena();
//		bici.muovi();
//		bici.frena();
//	} 
	

}
