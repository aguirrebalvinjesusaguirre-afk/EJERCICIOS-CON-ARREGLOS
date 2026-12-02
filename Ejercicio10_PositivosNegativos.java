
public class Ejercicio10_PositivosNegativos {
    static final String RESET = "\u001B[0m";
    static final String ROJO = "\u001B[31m";
    static final String VERDE = "\u001B[32m";
    static final String AZUL = "\u001B[34m";
    static final String MORADO = "\u001B[35m";

    public static void main(String[] args) {
        int[] numeros = {5, -3, 8, 12, -7, 4, 9, -1, 6, 15};
        int positivos = 0;
        int negativos = 0;

        System.out.print("Arreglo: ");
        mostrar(numeros, AZUL);

        for (int numero : numeros) {
            if (numero > 0) {
                positivos++;
            } else if (numero < 0) {
                negativos++;
            }
        }

        System.out.println(VERDE + "Positivos: " + positivos + RESET);
        System.out.println(ROJO + "Negativos: " + negativos + RESET);
    }

    static void mostrar(int[] arreglo, String color) {
        for (int numero : arreglo) {
            System.out.print(color + numero + " " + RESET);
        }
        System.out.println();
    }
}
