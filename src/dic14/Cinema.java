package dic14;
import java.util.ArrayList;


public class Cinema {
	private int posti = 300;
	private int spettatori;
	
	
	private ArrayList<Integer>zonaSinistra = new ArrayList<>();
	private ArrayList<Integer>zonaCentrale = new ArrayList<>();
	private ArrayList<Integer>zonaDestra = new ArrayList<>();
	
	 public int getPosti() { // metodo getter per i posti a sedere
			return posti;
		}// fine metodo getPosti()
	public int getSpettatori() { // metodo getter per i spettatori
		return spettatori;
	}// fine metodo getSpettatori()
	public void setSpettatori(int spettatori){ // metodo setter per i spettatori

		if(spettatori <=0) { // il numero degli spettatori inseriti non deve essere zero in negativo.
			System.out.println("Errore! Numero inserito non valido");
		
		}else if(spettatori > getPosti() ) {
			System.out.println("Siamo spiacenti, i posti disponibili sono esauriti. Verranno assegnati " + getPosti() + " posti massimi.");
			this.spettatori = getPosti();
		}else{
			this.spettatori = spettatori;	
		}
	}// fine metodo setSpettatori()
	
	
	public void setZonaSinistra(int biglietto) {
		this.zonaSinistra.add(biglietto);
	}
	
	public ArrayList<Integer>getZonaSinistra() { // metodi getter per le tre ArrayList
		return zonaSinistra;
	}
	public void setZonaCentrale(int biglietto) {
		this.zonaCentrale.add(biglietto);
	}
	
	public ArrayList<Integer>getZonaCentrale() {
		return zonaCentrale;
	}
	public void setZonaDestra(int biglietto) {
		this.zonaDestra.add(biglietto);
	}
	public ArrayList<Integer>getZonaDestra() {
		return zonaDestra;

	}
	
	
	 public void distribuisciBiglietti( ) {
		 int zonaCorrente = 1; 
		 for(int i = 1; i<= getSpettatori(); i++) { // ciclo for per distribuire i biglietti nelle varie zone: 'i' rappresenta il numero di biglietto corrente
			        if (zonaCorrente == 1) {
			        	setZonaCentrale(i);
			            zonaCorrente = 2;
			        } else if (zonaCorrente == 2) {
			        	setZonaSinistra(i);
			            zonaCorrente = 3;
			        } else if (zonaCorrente == 3) {
			        	setZonaDestra(i);
			            zonaCorrente = 1;
			        }
			  		
			  		
	
		 }// fine ciclo for
	 }// fine metodo distribuisciBiglietti()
	 
	public void stampaBiglietti() { // metodo per stampare i biglietti
		System.out.print("Zona sinistra: ");
		for(int biglietto : getZonaSinistra()) {
			System.out.print( biglietto + " ");
		}
		
		System.out.println();// rigo vuoto per lasciare un po' di spazio
		
		System.out.print("Zona centrale: ");
		for(int biglietto : getZonaCentrale()) {
			System.out.print( biglietto + " ");
		}
		
		System.out.println();// rigo vuoto ...
		
		System.out.print("Zona destra: ");
		for(int biglietto : getZonaDestra()) {
			System.out.print( biglietto + " ");
		}
		
		System.out.println();// rigo vuoto ...
		
		// stampa del riepilogo

		  System.out.println("Assegnati " + getZonaSinistra().size() +" posti a sinistra, " + getZonaCentrale().size() + " posti al centro, " + getZonaDestra().size() + " posti a destra.");   
	         System.out.println("Totale spettatori: " + getSpettatori());
		
		
		
	}

}
