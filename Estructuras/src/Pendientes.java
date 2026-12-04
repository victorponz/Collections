import java.util.HashMap;
import java.util.Map;

public class Pendientes {
    public static int parejasDePendientes(int[] pendientes){
        // Creamos un mapa para guardar en la clave el identificador de pendiente y en
        // en el valor cuántas veces se repite;
        Map<Integer, Integer> mapa = new HashMap<>();
        int parejas = 0;
        int cuantosIguales;
        // Hacemos un for por cada clave del array. La clave es el número del pendiente
        for (int pendiente : pendientes) {
            // Buscamos cuántos hay y si no está todavía el pendiente en el mapa, inicializamos a 0
            cuantosIguales = mapa.getOrDefault(pendiente, 0);

            //Ya solo falta ponerlo en el mapa, aumentando el contador de pendientes iguales
            mapa.put(pendiente, cuantosIguales + 1);

            /*
            En una sola instrucción
            mapa.put(pendiente, mapa.getOrDefault(pendiente, 0) + 1);
             */
        }
        // Ahora sacamos todos los valores
        for (Integer cuantos : mapa.values()) {
            // Y para contar cuántas parejas hay, solo hay que dividir entre 2 de tal forma que
            // los picos de 1 no los contamos
            /*
            4 1 -> 1 / 2 = 0 parejas
            5 2 -> 2 / 2 = 1 pareja
            6 3 -> 3 / 2 = 1 pareja
            7 4 -> 4 / 2 = 2 parejas
             */
            parejas += cuantos / 2;
        }
        return parejas;
    }

    public static void main(String[] args) {
        System.out.println(parejasDePendientes(new int[]{1, 3, 3, 1, 1, 5, 5, 5}));

    }

}
