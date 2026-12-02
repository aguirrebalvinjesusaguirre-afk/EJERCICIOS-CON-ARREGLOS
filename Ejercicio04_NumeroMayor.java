

public class Ejercicio04_NumeroMayor {

    static final String RESET = "\u001B[0m";
    static final String VERDE = "\u001B[32m";
    static final String MORADO = "\u001B[35m";

    public static void main(String[] args) {

        int[] numeros = {25, 60, 12, 95, 43, 8};

        int mayor = numeros[0];
        for (int i = 1; i < numeros.length; i++) {
            if (numeros[i] > mayor) {
                mayor = numeros[i];
            }
        }

        System.out.println(VERDE + "El número mayor es: " + mayor + RESET);
    }
}
