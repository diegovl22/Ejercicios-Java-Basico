import java.util.Scanner;
public class Ejercicio10 {
    /*
     * Ejercicio 10: Menú interactivo
     * 🎯 Objetivo: Combinar while, switch y Scanner.
     * Crea un menú que muestre opciones como:
     * 1️⃣ Sumar dos números
     * 2️⃣ Restar
     * 3️⃣ Multiplicar
     * 4️⃣ Salir
     * El programa se repite hasta que el usuario elija salir.
     *
     * 💡 Extra: Usa un do-while para hacerlo más natural.
     */

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int opcion;

        do {
            System.out.println("\nMENÚ");
            System.out.println("\n" + 1 + " Sumar dos números");
            System.out.println(2 + " Restar");
            System.out.println(3 + " Multiplicar");
            System.out.println(4 + " Salir");
            System.out.println("Elige una opción");

            opcion = sc.nextInt();

            switch (opcion) {
                case 1:
                    System.out.println("Suma");
                    System.out.println("Ingrese número");
                    int num1 = sc.nextInt();
                    System.out.println("Ingrese número");
                    int num2 = sc.nextInt();
                    int resultado = num1 + num2;
                    System.out.println("Resultado: " + resultado);
                    break;
                case 2:
                    System.out.println("Resta");
                    System.out.println("Ingrese número");
                    int numResta1 = sc.nextInt();
                    System.out.println("Ingrese número");
                    int numResta2 = sc.nextInt();
                    int resultadoResta = numResta1 - numResta2;
                    System.out.println("Resultado: " + resultadoResta);
                    break;
                case 3:
                    System.out.println("Multiplicar");
                    System.out.println("Ingrese número");
                    int numMult1 = sc.nextInt();
                    System.out.println("Ingrese número");
                    int numMult2 = sc.nextInt();
                    int resultadoMult = numMult1 * numMult2;
                    System.out.print("Resultado: " + resultadoMult);
                    break;
                case 4:
                    System.out.println("Salir");
                    break;

                default:
            }
        } while (opcion != 4);
    }
}
