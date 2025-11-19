import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class Botin {

    public static void main(String[] args) {
        System.out.println(repartir(2, new int[]{10, 20, 50, 200, 500}).toString());
        System.out.println(repartir(8, new int[]{50, 20, 100, 200, 500, 10, 50}).toString());
    }

    public static  Map<Integer, ArrayList<Integer>> repartir(int participantes, int[] billetes) {
        // En este mapa nos guardamos el número de ladrón como clave y como valor una cadena con los billetes
        Map<Integer, ArrayList<Integer>> reparto = new HashMap<>();
        ArrayList<Integer> botinLadronActual;

        for (int i = 0; i < billetes.length; i++) {
            /*
            La única dificultad es hacer el reparto circular y se consigue usando el operador '%'
            Por ejemplo:
                 1 2 3 4 - como lista de participantes
                 si quiero dar la vuelta (es decir que el 5 se convierta en 1, el 6 en 2, ...)
                 5 % 4 = 1 // 4 Es el número de elementos en la lista
                 6 % 4 = 2
                 .......
                 9 % 4 = 1
                 10 % 4 = 2

            */
            botinLadronActual = reparto.getOrDefault(i % participantes, new ArrayList<>());
            //Añadimos el billete actual a la lista de loa billetes del ladrón que le toca el turno
            botinLadronActual.add(billetes[i]);
            reparto.put(i % participantes, botinLadronActual);
        }
        return reparto;
    }
}
