

public class Ejercicio11_CopiarArreglo {

    static final String RESET = "\u001B[0m";
    static final String VERDE = "\u001B[32m";
    static final String AMARILLO = "\u001B[33m";
    static final String AZUL = "\u001B[34m";
    static final String MORADO = "\u001B[35m";

    public static void main(String[] args) {

        int[] original = {10, 20, 30, 40, 50, 60, 70, 80, 90, 100};
        int[] copia = new int[original.length];

        for (int i = 0; i < original.length; i++) {
            copia[i] = original[i];
        }

        System.out.println(AMARILLO + "Arreglo original:" + RESET);
        mostrar(original, AZUL);
        System.out.println();
        System.out.println(AMARILLO + "Arreglo copiado:" + RESET);
        mostrar(copia, VERDE);
    }

    static void mostrar(int[] arreglo, String color) {
        for (int numero : arreglo) {
            System.out.print(color + numero + " " + RESET);
        }
        System.out.println();
    }
}
