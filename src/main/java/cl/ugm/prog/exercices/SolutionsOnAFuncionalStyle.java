package cl.ugm.prog.exercices;

import java.util.InputMismatchException;
import java.util.Scanner;
import java.util.stream.IntStream;

public class SolutionsOnAFuncionalStyle {

    public static void main(final String[] args) {
		var app = new SolutionsOnAFuncionalStyle();
		app.exercice01();
        try(final Scanner scan = new Scanner(System.in)) {
            app.exercice02(scan);
            app.exercice03(scan);
		}
	}

    private void exercice03(final Scanner scan) {
    }

    private void exercice02(final Scanner scan) {
        try {
            System.out.print("Ingresa un número entre 1 y 100: ");
            final int numero = scan.nextInt();
            if(numero > 0 && numero < 101) {
                System.out.println("¡Número aceptado!");
            } else {
                System.out.println("Error: El número debe estar entre 1 y 100. Intente de nuevo.");
                exercice02(scan);
            }
        } catch (final InputMismatchException ime) {
            System.out.println("Error: No es un numero entero. Intente de nuevo.");
            scan.next();
            exercice02(scan);
        }
    }

    private void exercice01() {
        IntStream
            .rangeClosed(0, 50)
            .filter(i -> i%5 == 0)
            .forEach(System.out::println);
    }
}
