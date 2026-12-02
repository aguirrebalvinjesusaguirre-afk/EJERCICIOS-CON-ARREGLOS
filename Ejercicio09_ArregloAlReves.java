

public class Ejercicio09_ArregloAlReves {

    static final String RESET = "\u001B[0m";
    static final String VERDE = "\u001B[32m";
    static final String MORADO = "\u001B[35m";

    public static void main(String[] args) {

        int[] numeros = {10, 20, 30, 40, 50, 60, 70, 80};

        for (int i = numeros.length - 1; i >= 0; i--) {
            System.out.println(VERDE + numeros[i] + RESET);
        }
    }
}
