

import java.util.Scanner;
public class Ejercicio12_PosicionNumero {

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

        int[] numeros = {3, 7, 11, 15, 19, 22, 26, 30, 34, 38, 41, 45, 49, 53, 57};
        System.out.print("Arreglo: ");
        mostrar(numeros, AZUL);
        int buscado = leerEntero(teclado, "Ingrese un número: ");
        int posicion = -1; // -1 significa "no encontrado"
        for (int i = 0; i < numeros.length; i++) {
            if (numeros[i] == buscado) {
                posicion = i + 1; // las posiciones se cuentan desde 1
                break;
            }
        }
        if (posicion != -1) {
            System.out.println(VERDE + "El número se encuentra en la posición " + posicion + RESET);
        } else {
            System.out.println(ROJO + "El número no se encuentra en el arreglo" + RESET);
        }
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
