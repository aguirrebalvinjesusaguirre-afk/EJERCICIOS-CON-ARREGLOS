

public class Ejercicio03_CalcularPromedio {

    static final String RESET = "\u001B[0m";
    static final String VERDE = "\u001B[32m";
    static final String MORADO = "\u001B[35m";
    static final String CELESTE = "\u001B[36m";

    public static void main(String[] args) {

        int[] notas = {15, 18, 14, 17, 16};
        int suma = 0;

        for (int nota : notas) {
            suma += nota;
        }

        // (double) permite obtener el promedio con decimales
        double promedio = (double) suma / notas.length;

        System.out.println(VERDE + "Suma de notas: " + suma + RESET);
        System.out.println(CELESTE + "Promedio: " + promedio + RESET);
    }
}
