import java.util.Scanner;
public class Ejercicio2 {
    /*
    Ejercicio 2: Solicita dos números y muestra:
    La suma
    La resta
    La multiplicación
    La división (manejando el caso de división entre 0)
    Extra: Permite al usuario elegir la operación mediante un menú (switch).
     */
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Calculadora:");

        System.out.println("\nEscribe primer numero: ");
        int num1 = sc.nextInt();
        System.out.println("Escribe segundo numero: ");
        int num2 = sc.nextInt();

        System.out.println("Escoja del 1 al 4 que operación quiere realizar");
        System.out.println(1 + " Suma");
        System.out.println(2 + " Resta");
        System.out.println(3 + " MultiplicaciÓn");
        System.out.println(4 + " División");
        int opcion = sc.nextInt();

        switch (opcion) {
            case 1:
                System.out.println("La suma de: " + num1 + " y " + num2 + " es " + (num1 + num2));
                break;
            case 2:
                System.out.println("La resta de: " + num1 + " y " + num2 + " es " + (num1 - num2));
                break;
            case 3:
                System.out.println("La multiplicación de: " + num1 + " y " + num2 + " es " + (num1 * num2));
                break;
            case 4:
                System.out.println("La divison de: " + num1 + " y " + num2 + " es " + (num1 / num2));
                break;
            default:
        }
    }
}
