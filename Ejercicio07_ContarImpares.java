
public class Ejercicio07_ContarImpares {
    static final String RESET = "\u001B[0m";
    static final String VERDE = "\u001B[32m";
    static final String AZUL = "\u001B[34m";
    static final String MORADO = "\u001B[35m";
    public static void main(String[] args) {

        int[] numeros = {2, 5, 8, 11, 14, 17, 20, 23, 26, 28};
        int contador = 0;
        System.out.print("Arreglo: ");
        mostrar(numeros, AZUL);
        for (int numero : numeros) {
            if (numero % 2 != 0) {
                contador++;
            }
        }

        System.out.println(VERDE + "Cantidad de números impares: " + contador + RESET);
    }
    static void mostrar(int[] arreglo, String color) {
        for (int numero : arreglo) {
            System.out.print(color + numero + " " + RESET);
        }
        System.out.println();
    }
}
