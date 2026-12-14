package dic14;

import java.util.Scanner;

public class Cinema {
	private int posti = 300;
	private int spettatori;
	Scanner input = new Scanner(System.in);
	
	private int[] zonaSinistra = new int[100]; // creazione di tre array in base alle zone della sala. Ognuna ha 100 posti.
	private int[] zonaCentrale = new int[100];
	private int[] zonaDestra = new int[100];
	private int bigliettiSinistra = 0; // variabile private inizizializzata
	private int bigliettiCentrale = 0;
	private int bigliettiDestra = 0;
	
	public void inserisciSpettatori(){
		System.out.println("Quanti spettatori ci sono?");
		int inseriti = input.nextInt(); // input per inserire il numero di spettatori
		if(inseriti <=0 || inseriti > posti ) { // il numero degli spettatori inseriti non deve essere in negativo ne superare il numero di posti disponibile
			System.out.println("Errore! Numero inserito non valido");
		
		}else {
			this.spettatori = inseriti;	
		}
	}// fine metodo inserisciSpettatori()
	 public void distribuisciBiglietti() {
		 int zonaCorrente = 1; // creo una variabile "segnaposto" e la chiamo zonaCorrente, che parte da uno (zona centrale)
		 // 1 = zona centrale , 2 = zona  sinistra, 3 = zona destra
		 for(int i = 1; i<= spettatori; i++) { // ciclo for per distribuire i biglietti nelle varie zone: 'i' rappresenta il numero di biglietto corrente
			 	
			  		if( zonaCorrente == 1) { 
			  			zonaCentrale[bigliettiCentrale]=i; // metto il biglietto nella prima zona disponibile che è quella centrale
			  			bigliettiCentrale++; // incrementa di una posizione per il prossimo giro
			  			zonaCorrente = 2; // il prossimo biglietto inserito andrà a sinistra
			  		}else if (zonaCorrente == 2) { // quando metto il biglietto in zona sinistra...
			  			 zonaSinistra[bigliettiSinistra] = i;
			  			 bigliettiSinistra++;
			  			zonaCorrente = 3; // ...il prossimo biglietto andrà a destra
			  		}else if (zonaCorrente == 3){ //quando metto il biglietto a destra...
			  			zonaDestra[bigliettiDestra]=i;
			  			bigliettiDestra++;
			  			zonaCorrente = 1; // resetto e al prossimo giro il biglietto andrà al centro
			  		}
			  	
			 
		 }// fine ciclo for
	 }// fine metodo distribuisciBiglietti()
	 
	public void stampaBiglietti() {
		// stampo i singoli biglietti per zona
		
	    // zona sinistra
		System.out.print("Zona sinistra: ");
	    for(int i = 0; i < bigliettiSinistra; i++) {
	        System.out.print(zonaSinistra[i] + " ");
	    }
	    System.out.println(); // rigo vuoto per lasciare spazio
	    
	        // zona centrale
	        System.out.print("Zona centrale: ");
	        for(int i = 0; i < bigliettiCentrale; i++) {
	            System.out.print(zonaCentrale[i] + " ");
	        }
	        System.out.println(); // rigo vuoto per lasciare spazio
	         // zona destra   
	            System.out.print("Zona Destra: ");
	            for(int i = 0; i < bigliettiDestra; i++) {
	                System.out.print(zonaDestra[i] + " ");
	                
	            }
	            System.out.println(); // rigo vuoto per lasciare spazio
	        
	         System.out.println("Assegnati " + bigliettiSinistra +" posti a sinistra, " +  bigliettiCentrale + " posti al centro, " + bigliettiDestra + " posti a destra.");   
	         System.out.println("Totale spettatori: " + spettatori);
		
		
		
	}

}
