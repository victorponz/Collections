import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

public class Botin {

    public static void main(String[] args) {
        System.out.println(repartir(2, new int[]{10, 20, 50, 200, 500}).toString());
        System.out.println(repartir(3, new int[]{50, 20, 100, 200, 500, 10, 50}).toString());
    }

    public static  Map<Integer, String> repartir(int participantes, int[] billetes) {
        // En este mapa nos guardamos el número de ladrón como clave y como valor una cadena con los billetes
        Map<Integer, String> reparto = new HashMap<Integer, String>();
        for (int i = 0; i < billetes.length; i++) {
            // La única dificultad es hacer el reparto circular y se consigue usando el operador '%'
            String botin = reparto.get(i % participantes);
            // Si todavía no estaba el ladrón en el mapa, añadimos el billete
            if (botin == null) {
                reparto.put(i % participantes, billetes[i] + "");
            } else {
                //En este caso añadimos el billete al final, anteponiendo un espacio
                reparto.put(i % participantes, botin + " " + billetes[i]);
            }
        }
        return reparto;
    }
}
