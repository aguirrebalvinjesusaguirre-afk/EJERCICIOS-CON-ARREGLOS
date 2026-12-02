/**
 * Ejercicio 1: Mostrar los elementos de un arreglo.
 */
public class Ejercicio01_MostrarElementos {

    // Códigos ANSI para dar color al texto de la consola
    static final String RESET = "\u001B[0m";
    static final String VERDE = "\u001B[32m";
    static final String MORADO = "\u001B[35m";

    public static void main(String[] args) {
        System.out.println(MORADO + "=== Ejercicio 1: Mostrar los elementos de un arreglo ===" + RESET);

        int[] numeros = {10, 20, 30, 40, 50};

        // Recorre el arreglo y muestra un número debajo del otro
        for (int i = 0; i < numeros.length; i++) {
            System.out.println(VERDE + numeros[i] + RESET);
        }
    }
}
