import java.util.Scanner;


public class Ejercicio17_EliminarElemento {

    // Códigos ANSI para dar color al texto de la consola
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

        int[] numeros = {10, 20, 30, 40, 50, 60, 70, 80, 90, 100};

        System.out.println(AMARILLO + "Antes:" + RESET);
        mostrar(numeros, AZUL);
        System.out.println();

        int eliminar = leerEntero(teclado, "Ingrese el número a eliminar: ");

        // Primero se busca la posición del número
        int posicion = -1;
        for (int i = 0; i < numeros.length; i++) {
            if (numeros[i] == eliminar) {
                posicion = i;
                break;
            }
        }

        if (posicion == -1) {
            System.out.println(ROJO + "El número no existe en el arreglo. No se eliminó nada." + RESET);
            return;
        }

        // Un arreglo no cambia de tamaño: se crea otro con un espacio menos
        int[] resultado = new int[numeros.length - 1];
        int j = 0;
        for (int i = 0; i < numeros.length; i++) {
            if (i != posicion) {
                resultado[j] = numeros[i];
                j++;
            }
        }

        System.out.println();
        System.out.println(AMARILLO + "Después:" + RESET);
        mostrar(resultado, VERDE);
    }

    // Muestra los elementos de un arreglo en una sola línea
    static void mostrar(int[] arreglo, String color) {
        for (int numero : arreglo) {
            System.out.print(color + numero + " " + RESET);
        }
        System.out.println();
    }

    // Pide un número entero y repite la pregunta si el dato no es válido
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
