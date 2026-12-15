package dic14;

import java.util.Scanner;

public class CinemaTest {
	public static void main(String[] args) {
		Cinema mioCinema = new Cinema();
		Scanner input = new Scanner(System.in); 
		
		System.out.println("Quanti spettatori ci sono?"); 
		int numeroSpettatori =input.nextInt();
		mioCinema.setSpettatori(numeroSpettatori);
		
		
		mioCinema.distribuisciBiglietti();
		mioCinema.stampaBiglietti();
		input.close(); 
		

	}

}
