


public class Ejercicio18_UnirArreglos {

    static final String RESET = "\u001B[0m";
    static final String VERDE = "\u001B[32m";
    static final String MORADO = "\u001B[35m";

    public static void main(String[] args) {
        int[] primero = {5, 10, 15, 20, 25};
        int[] segundo = {30, 35, 40, 45, 50};
        int[] unido = new int[primero.length + segundo.length];
        for (int i = 0; i < primero.length; i++) {
            unido[i] = primero[i];
        }
        for (int i = 0; i < segundo.length; i++) {
            unido[primero.length + i] = segundo[i];
        }
        mostrar(unido, VERDE);
    }
    static void mostrar(int[] arreglo, String color) {
        for (int numero : arreglo) {
            System.out.print(color + numero + " " + RESET);
        }
        System.out.println();
    }
}
