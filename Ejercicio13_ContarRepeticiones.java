

import java.util.Scanner;
public class Ejercicio13_ContarRepeticiones {
    static final String RESET = "\u001B[0m";
    static final String ROJO = "\u001B[31m";
    static final String VERDE = "\u001B[32m";
    static final String AMARILLO = "\u001B[33m";
    static final String AZUL = "\u001B[34m";
    static final String MORADO = "\u001B[35m";
    public static void main(String[] args) {
        ejecutar(new Scanner(System.in));
    }
    static void ejecutar(Scanner teclado) {
        int[] numeros = {8, 3, 5, 8, 2, 3, 8, 9, 5, 8};
        System.out.print("Arreglo: ");
        mostrar(numeros, AZUL);
        int buscado = leerEntero(teclado, "Ingrese un número: ");
        int veces = 0;
        for (int numero : numeros) {
            if (numero == buscado) {
                veces++;
            }
        }
        String palabra = (veces == 1) ? " vez." : " veces.";
        System.out.println(VERDE + "El número " + buscado + " aparece " + veces + palabra + RESET);
    }
    static void mostrar(int[] arreglo, String color) {
        for (int numero : arreglo) {
            System.out.print(color + numero + " " + RESET);
        }
        System.out.println();
    }

    static int leerEntero(Scanner teclado, String mensaje) {
        while (true) {
            System.out.print(AMARILLO + mensaje + RESET);
            String texto = teclado.nextLine().trim();
            try {
                return Integer.parseInt(texto);
            } catch (NumberFormatException e) {
                System.out.println(ROJO + "Dato no válido. Escriba un número entero." + RESET);
            }
        }
    }
}
