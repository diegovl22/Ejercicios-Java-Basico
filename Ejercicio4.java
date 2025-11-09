import java.util.Scanner;
public class Ejercicio4 {
    /*
     * Ejercicio 4: Mayor de tres números
     * Objetivo: Uso de condicionales anidados o Math.max.
     * Pide tres números e imprime cuál es el mayor.
     * Extra: Indica si hay números iguales entre ellos.
     */

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Ingresa el numero: ");
        int num1 = sc.nextInt();
        System.out.print("Ingresa el numero: ");
        int num2 = sc.nextInt();
        System.out.print("Ingresa el numero: ");
        int num3 = sc.nextInt();

        int maximo = Math.max(num3, Math.max(num1, num2));
        System.out.println("El número mayor es: " + maximo);
    }
}
