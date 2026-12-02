
public class Ejercicio16_SegundoMayor {

    static final String RESET = "\u001B[0m";
    static final String VERDE = "\u001B[32m";
    static final String AZUL = "\u001B[34m";
    static final String MORADO = "\u001B[35m";
    static final String CELESTE = "\u001B[36m";

    public static void main(String[] args) {

        int[] numeros = {45, 85, 12, 90, 33, 67};

        int mayor = Integer.MIN_VALUE;
        int segundo = Integer.MIN_VALUE;

        System.out.print("Arreglo: ");
        mostrar(numeros, AZUL);

        for (int numero : numeros) {
            if (numero > mayor) {
                segundo = mayor; 
                mayor = numero;
            } else if (numero > segundo && numero != mayor) {
                segundo = numero;
            }
        }

        System.out.println(VERDE + "Mayor: " + mayor + RESET);
        System.out.println(CELESTE + "Segundo mayor: " + segundo + RESET);
    }

    static void mostrar(int[] arreglo, String color) {
        for (int numero : arreglo) {
            System.out.print(color + numero + " " + RESET);
        }
        System.out.println();
    }
}
