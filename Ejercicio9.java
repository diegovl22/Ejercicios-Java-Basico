import java.util.Random;
import java.util.Scanner;
public class Ejercicio9 {
    /*
     * Ejercicio 9: Adivina el número
     * 🎯 Objetivo: Bucles, operadores relacionales y aleatorios.
     * Genera un número aleatorio entre 1 y 50. El usuario debe adivinarlo. Después de cada intento, muestra si el número es mayor o menor.
     * 💡 Extra: Cuenta el número de intentos usados.
     */

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Random random = new Random();

        int numSecreto = random.nextInt(50) + 1;
        int intento;
        int contador = 0;
        boolean adivino = false;

        System.out.println("Adivine el número del 1 al 50");

        while (!adivino) {
            System.out.println("Ingrese el número del 1 al 50");

            if (sc.hasNextInt()) {
                intento = sc.nextInt();
                contador++;

                if (intento == numSecreto) {
                    adivino = true;
                    System.out.println("Adivine el numero del 1 al 50 era " + numSecreto);
                } else if (intento < numSecreto) {
                    System.out.println("El número es mayor que " + intento + " intenta de nuevo.");
                } else {
                    System.out.println("El número es menor que " + intento + " intenta de nuevo.");
                }
            }
        }
        System.out.println("Total de intentos: " + contador + " intentos de adivino");
    }
}
