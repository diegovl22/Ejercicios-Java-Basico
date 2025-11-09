import java.util.Scanner;

public class Ejercicio5 {
    /*Ejercicio 5: Contador de números
     * 🎯 Objetivo: Uso de bucles for y contadores.
     * Pide un número N y muestra todos los números del 1 al N.
     * Extra: Muestra también la suma total de esos números.
    */
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("Ingresa el número: ");
        int num = sc.nextInt();

        if (num <= 1) {
            System.out.println("El numero tiene que ser mayor a 1");
            return;
        }

        System.out.println("Los números anteriores de " + num + " son:");

        for (int i = 1; i < num; i++ ) {
            System.out.println(i);
        }
    }
}
