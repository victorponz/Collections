import java.util.ArrayList;
import java.util.Collections;
import java.util.Scanner;

public class Coches {
    public static void main(String[] args) {
        ArrayList<String> coches = new ArrayList<String>();
        Scanner teclado = new Scanner(System.in);
        String coche;
        do {
            System.out.println("Introduzca un coche (cadena vacía para acabar)");
            coche = teclado.nextLine();
            if (!coche.isEmpty())
                coches.add(coche);
        } while (!coche.isEmpty());

        Collections.sort(coches);

        for (String cocheActual : coches) {
            System.out.println(cocheActual);
        }
    }
}
