package cl.ugm.prog.exercices;

import java.util.InputMismatchException;
import java.util.Scanner;

public class Application {

	private static final int MINIMAL_AGE = 0;
	private static final int MAX_AGE = 200;

	public static void main(final String[] args) {
		var app = new Application();
		app.exercice01();
		app.exercice02();
		app.exercice03();	
	}

	
	/**
	 * Contador de Múltiplos con for e if
	 */
	private void exercice01() {
		for(int i=0; i<50; i++) {
			if(i%5==0) {
				System.out.println(i);
			}
		}
	}
	
	/**
	 * 
	 */
	private void exercice02() {
		try(final Scanner scan = new Scanner(System.in)) {
			boolean isOk = false;
			do {
				try {
					System.out.print("Ingresa un número entre 1 y 100: ");
					final int numero = scan.nextInt();
					if(numero > 0 && numero < 101) {
						System.out.println("¡Número aceptado!");
						isOk = true;
					} else {
						System.out.println("Error: El número debe estar entre 1 y 100. Intente de nuevo.");
					}
				} catch (final InputMismatchException ime) {
					System.out.println("Error: No es un numero entero. Intente de nuevo.");
					continue;
				}					
			} while (!isOk);
		}
	}

	private void exercice03() {
		 try(final Scanner scan = new Scanner(System.in)) {
			System.out.println("Ingrese la edad de 10 personas");
			int ninyos = 0;
			int adolecentes = 0;
			int adultos = 0;
			for(int i=0; i<10; i++) {
				System.out.println("Edad: ");
				try {
					final int edad = scan.nextInt();
					if(edad >= MINIMAL_AGE && edad <= 12) {
						ninyos++; 
					} else if(edad >= 13 && edad <= 17) {
						adolecentes++;
					} else if(edad >= 18 && edad <= MINIMAL_AGE) {
						adultos++;
					} else if(edad > MAX_AGE || edad < MINIMAL_AGE) {
						System.out.println("Error, no es un entero valido, vuelve a intentar");
						i--;
						continue;
					} 
					else {
						System.out.println("Error, no es un entero valido, vuelve a intentar");
						i--;
						continue;	
					}
				} catch (final InputMismatchException ime) {
					System.out.println("Error, no es un entero, vuelve a intentar");
					i--;
					continue;
				}
			}
			System.out.println("Total de Niños: [" + ninyos + "]");
			System.out.println("Total de Adolescentes: [" + adolecentes + "]");
			System.out.println("Total de Adultos: [" + adultos + "]");
		}
	}

}
