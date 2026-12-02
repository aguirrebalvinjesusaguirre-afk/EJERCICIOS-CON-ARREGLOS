

public class Ejercicio20_SepararParesImpares {

    static final String RESET = "\u001B[0m";
    static final String VERDE = "\u001B[32m";
    static final String AMARILLO = "\u001B[33m";
    static final String MORADO = "\u001B[35m";
    public static void main(String[] args) {
        int[] numeros = {1, 2, 3, 4, 5, 6, 7, 8, 9, 10,
                         11, 12, 13, 14, 15, 16, 17, 18, 19, 20};
        int cantidadPares = 0;
        for (int numero : numeros) {
            if (numero % 2 == 0) {
                cantidadPares++;
            }
        }
        int[] pares = new int[cantidadPares];
        int[] impares = new int[numeros.length - cantidadPares];
        int p = 0; 
        int q = 0; 
        for (int numero : numeros) {
            if (numero % 2 == 0) {
                pares[p++] = numero;
            } else {
                impares[q++] = numero;
            }
        }
        System.out.println(AMARILLO + "Números pares:" + RESET);
        mostrar(pares, VERDE);
        System.out.println();
        System.out.println(AMARILLO + "Números impares:" + RESET);
        mostrar(impares, MORADO);
    }

    static void mostrar(int[] arreglo, String color) {
        for (int numero : arreglo) {
            System.out.print(color + numero + " " + RESET);
        }
        System.out.println();
    }
}
