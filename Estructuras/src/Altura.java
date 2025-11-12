import java.util.ArrayList;
import java.util.Scanner;

public class Altura {

    // Esta variable está fuera de todos los métodos. De esta forma se puede acceder
    // a ella en todos ellos
    static ArrayList<Double> alturas = new ArrayList<>();

    public static void main(String[] args) {
        int numAlumnos = numeroAlumnos();
        leerAlturas(numAlumnos);
        mostrarResultados();
    }
    public static int numeroAlumnos() {
        Scanner teclado = new Scanner(System.in);
        System.out.println("Cuántos alumnos? ");
        return teclado.nextInt();
    }

    public static double calcularMedia() {
        Double suma = 0D;
        for (Double altura : alturas) {
            suma += altura;
        }
        return suma / alturas.size();
    }

    public static int calcularAlumnosAlturaSuperior(Double media) {
        int total = 0;
        // Recorremos las alturas y vamos contando una más si está por encima de la media
        for (Double altura : alturas) {
            if (altura > media)
                total++;
        }
        return total;
    }

    public static int calcularAlumnosAlturaInferior(Double media) {
        int total = 0;
        // Recorremos las alturas y vamos contando una más si está por debajo de la media
        for (Double altura : alturas) {
            if (altura < media)
                total++;
        }
        return total;
    }

    public static void mostrarResultados() {
        Double media = calcularMedia();
        int superior = calcularAlumnosAlturaSuperior(media);
        int inferior = calcularAlumnosAlturaInferior(media);
        System.out.println("Las alturas son las siguientes:");
        for (Double altura : alturas)
            System.out.print(altura + ", ");
        System.out.println("");
        System.out.printf("La altura media es %f%n", media);
        System.out.printf("El número de alumnos con una altura superior es %d%n", superior);
        System.out.printf("El número de alumnos con una altura inferior es %d%n", inferior);
    }

    public static void leerAlturas(int numAlumnos) {
        Scanner teclado = new Scanner(System.in);
        System.out.printf("Introduzca las %d alturas", numAlumnos);
        for (int i = 1; i <= numAlumnos; i++) {
            alturas.add(teclado.nextDouble());
        }
    }
}
