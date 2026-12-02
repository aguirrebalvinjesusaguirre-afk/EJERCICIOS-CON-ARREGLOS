
public class Ejercicio05_NumeroMenor {

    static final String RESET = "\u001B[0m";
    static final String VERDE = "\u001B[32m";
    static final String MORADO = "\u001B[35m";

    public static void main(String[] args) {

        int[] numeros = {25, 60, 12, 4, 43, 18};

        int menor = numeros[0];
        for (int i = 1; i < numeros.length; i++) {
            if (numeros[i] < menor) {
                menor = numeros[i];
            }
        }

        System.out.println(VERDE + "El número menor es: " + menor + RESET);
    }
}
