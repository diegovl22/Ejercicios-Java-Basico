import java.util.Scanner;
public class Ejercicio3 {
    /*
     * Ejercicio 3: Número par o impar
     * 🎯 Objetivo: Uso de if y operadores lógicos.
     * Pide al usuario un número entero y muestra si es par o impar.
     * 💡 Extra: Indica también si es positivo, negativo o cero.
     */

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Ingresa el numero: ");
        int num = sc.nextInt();

        if(num % 2 == 0) {
            System.out.println("El número " + num + " es par");
        } else {
            System.out.println("El número " + num + " no es par");
        }
    }
}
