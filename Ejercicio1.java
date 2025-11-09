import java.time.LocalDate;
import java.util.Scanner;

public class Ejercicio1 {
    /*
    Ejercicio 1: Hola, programador
    Crea un programa que pida tu nombre y edad por consola, y luego imprima un mensaje como
    "Hola, Carlos. Tienes 25 años. ¡Bienvenido a java!"
    Extra: Calcula en qué año de nacimiento y muéstralo también.
    "Hola, Carlos. Tienes 25 años. ¡Bienvenido a Java!, naciste en el año 2000"
     */
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Escribre tu nombre: ");
        String nombre = sc.nextLine();
        System.out.print("Escribre tu edad: ");
        int edad = sc.nextInt();

        int anioNacimiento = LocalDate.now().getYear() - edad;

        System.out.print("Hola, " + nombre + ". Tienes " + edad + ". ¡Bienvenido a java!" + ", naciste en el año " + anioNacimiento);
    }
}
