import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
public class Portales {

    public static void main(String[] args) {

        ArrayList<Integer> portales = new ArrayList<>(Arrays.asList(2, 4));
        System.out.println(repartir(0, portales));

        portales = new ArrayList<>((Arrays.asList(2, 5, 1)));
        System.out.println(repartir(3, portales));

        portales = new ArrayList<>((Arrays.asList(2, 4, 7)));
        System.out.println(repartir(3, portales));
    }
    private static int siguiente(ArrayList<Integer> portals, int desde){
        int diff, min = Integer.MAX_VALUE;
        int index = 0;
        for (int i = 0; i < portals.size(); i++) {
            // Calcular el mínimo desde el actual y en valor absoluto
            // Como está ordenado de menor a mayor, si dos portales están a la misma distancia,
            // el siguiente será el mayor
            diff = Math.abs(portals.get(i) - desde);
            if (diff <= min ){
                min = diff;
                index = i;
            }
        }
        return portals.get(index);
    }
    public static List<Integer> repartir(int aterriza, ArrayList<Integer> portales) {
        String result = "";
        int actual = aterriza;
        List<Integer> reparto = new ArrayList<>();
        Collections.sort(portales);
        while (!portales.isEmpty()) {
            actual = siguiente(portales, actual);
            reparto.add(actual);
            // Es importante hacer `Integer.valueOf(actual)` porque de lo contrario intenta
            // eliminar el elemento actual como índice y no elimina el número en sí
            portales.remove(Integer.valueOf(actual));
        }
        return reparto;
    }

}
