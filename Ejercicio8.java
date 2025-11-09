import java.util.Scanner;
public class Ejercicio8 {
    /*
     * Ejercicio 8: Suma hasta que el usuario diga “no”
     * 🎯 Objetivo: Uso de bucle while y condiciones lógicas.
     * El programa debe pedir números y sumarlos hasta que el usuario escriba “no” para terminar.
     * 💡 Extra: Muestra cuántos números ingresó el usuario.
     */

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int sumaTotal = 0;
        int contador = 0;
        String respuestaUsuario = "";

        while (!respuestaUsuario.equalsIgnoreCase("no")) {
            System.out.println("Ingresar números para sumar o escribir 'no' para terminar");
            respuestaUsuario = sc.next();

            if (respuestaUsuario.equalsIgnoreCase("no")) {
            } else {
                int numero = Integer.parseInt(respuestaUsuario);
                sumaTotal += numero;
                contador++;
                System.out.println("Suma: " + sumaTotal);
            }
        }
        System.out.println("La suma total es: " + sumaTotal);
        System.out.println("Números ingresados por el usuario: " + contador);
    }
}
