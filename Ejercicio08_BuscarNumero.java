import java.util.Scanner;
public class Ejercicio08_BuscarNumero {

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
        int[] numeros = {4, 9, 15, 23, 31, 42, 56, 68, 77, 90};
        System.out.print("Arreglo: ");
        mostrar(numeros, AZUL);
        int buscado = leerEntero(teclado, "Ingrese el número a buscar: ");
        boolean encontrado = false;

        for (int numero : numeros) {
            if (numero == buscado) {
                encontrado = true;
                break; 
            }
        }
        if (encontrado) {
            System.out.println(VERDE + "Número encontrado" + RESET);
        } else {
            System.out.println(ROJO + "Número no encontrado" + RESET);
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
