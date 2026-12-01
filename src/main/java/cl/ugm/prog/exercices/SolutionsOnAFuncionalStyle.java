package cl.ugm.prog.exercices;

import java.util.ArrayList;
import java.util.InputMismatchException;
import java.util.List;
import java.util.Scanner;
import java.util.stream.IntStream;

public class SolutionsOnAFuncionalStyle {

    private static final int MINIMAL_AGE = 0;
	private static final int MAX_AGE = 200;

    public static void main(final String[] args) {
		var app = new SolutionsOnAFuncionalStyle();
		app.exercice01();
        try(final Scanner scan = new Scanner(System.in)) {
            app.exercice02(scan);
            app.exercice03(scan);
		}
	}

    private void exercice03(final Scanner scan) {
        System.out.println("Ingrese la edad de 10 personas");
		final var edades = new ArrayList<Integer>();
        for(int i=0; i<10; i++) {
			System.out.println("Edad: ");
			try {
                final int edad = scan.nextInt();
                if(edad > MAX_AGE || edad < MINIMAL_AGE) {
                    i--;
                    System.out.println("Error, no es un entero valido, vuelve a intentar");
                    continue;
                }
                edades.add(edad);
			} catch (final InputMismatchException ime) {
				scan.next();
				i--;
				System.out.println("Error, no es un entero, vuelve a intentar");
				continue;
			}
		}
        final var contador = this.conteo(
              edades
            , 0
            , new Contador(0, 0, 0));
		System.out.println("Total de Niños: [" + contador.ninos() + "]");
		System.out.println("Total de Adolescentes: [" + contador.adolescentes() + "]");
		System.out.println("Total de Adultos: [" + contador.adultos() + "]");
    }

    private record Contador(int ninos, int adolescentes, int adultos) {}

    private Contador conteo(final List<Integer> edades, final int posicion, final Contador contador) {
        if(posicion >= edades.size()) {
            return contador;
        }

        final int edad = edades.get(posicion);

        if(edad >= MINIMAL_AGE && edad <= 12) {
            return this.conteo(
                  edades
                , posicion+1
                , new Contador(contador.ninos()+1, contador.adolescentes(), contador.adultos()));
        } else if(edad >= 13 && edad <= 17) {
            return this.conteo(
                  edades
                , posicion+1
                , new Contador(contador.ninos(), contador.adolescentes()+1, contador.adultos()));
        } else {
            return this.conteo(
                  edades
                , posicion+1
                , new Contador(contador.ninos(), contador.adolescentes(), contador.adultos()+1));
        }
    }

    private void exercice02(final Scanner scan) {
            System.out.print("Ingresa un número entre 1 y 100: ");
            int numero = 0;
            try {
                numero = scan.nextInt();
            } catch (final InputMismatchException ime) {
                System.out.println("Error: No es un numero entero. Intente de nuevo.");
                scan.next();
                exercice02(scan);
                return;
            }

            if(isCorrectNumber(numero)) {
                System.out.println("¡Número aceptado!");
            } else {
                System.out.println("Error: El número debe estar entre 1 y 100. Intente de nuevo.");
                exercice02(scan);
            }

    }

    private boolean isCorrectNumber(final int numero) {
        return numero > 0 && numero < 101;
    }

    private void exercice01() {
        IntStream
            .rangeClosed(1, 50)
            .filter(i -> i%5 == 0)
            .forEach(System.out::println);
    }
}
