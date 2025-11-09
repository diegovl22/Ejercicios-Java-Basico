import java.util.Scanner;

public class Ejercicio6 {
    /*
     * 🎯 Objetivo: Bucles y formato de salida.
     * Pide un número y muestra su tabla de multiplicar del 1 al 10.
     * 💡 Extra: Permite al usuario elegir hasta qué número mostrar la tabla.
     */
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("Introduce el numero de la tabla de multiplicación:");
        int num = sc.nextInt();

        System.out.println("Introduce el numero que quieres ver en la tabla:");
        int num2 = sc.nextInt();

        for (int i = 1; i <= num2; i++) {
            int resultado = num * i;

            System.out.println(num + " x " + i + " = " + resultado);
        }
    }
}
