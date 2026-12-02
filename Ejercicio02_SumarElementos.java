
public class Ejercicio02_SumarElementos {

    static final String RESET = "\u001B[0m";
    static final String VERDE = "\u001B[32m";
    static final String MORADO = "\u001B[35m";

    public static void main(String[] args) {

        int[] numeros = {10, 20, 30, 40, 50};
        int suma = 0;

        for (int i = 0; i < numeros.length; i++) {
            suma += numeros[i];
        }

        System.out.println(VERDE + "La suma total es: " + suma + RESET);
    }
}
