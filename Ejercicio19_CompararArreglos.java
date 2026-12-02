


public class Ejercicio19_CompararArreglos {
    static final String RESET = "\u001B[0m";
    static final String ROJO = "\u001B[31m";
    static final String VERDE = "\u001B[32m";
    static final String AZUL = "\u001B[34m";
    static final String MORADO = "\u001B[35m";

    public static void main(String[] args) {

        int[] primero = {10, 20, 30, 40, 50};
        int[] segundo = {10, 20, 30, 40, 50}; 

        System.out.print("Arreglo 1: ");
        mostrar(primero, AZUL);
        System.out.print("Arreglo 2: ");
        mostrar(segundo, MORADO);

        boolean iguales = primero.length == segundo.length;
        for (int i = 0; iguales && i < primero.length; i++) {
            if (primero[i] != segundo[i]) {
                iguales = false;
            }
        }

        if (iguales) {
            System.out.println(VERDE + "Los arreglos son iguales." + RESET);
        } else {
            System.out.println(ROJO + "Los arreglos son diferentes." + RESET);
        }
    }

    static void mostrar(int[] arreglo, String color) {
        for (int numero : arreglo) {
            System.out.print(color + numero + " " + RESET);
        }
        System.out.println();
    }
}
