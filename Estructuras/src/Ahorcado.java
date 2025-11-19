import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class Ahorcado {
    public static void main(String[] args) {
        System.out.println(ahorcado(7, "hola", "laho"));
    }
    /*
    Esta versión hace uso de ArrayList para almacenar las letras de la palabra
     */
    public static int ahorcado(int numFallos, String palabraOculta, String letrasPropuestas){
        // listaLetrasOcultas contiene los caracteres de palabraOculta pero sin repetir ninguna.
        // De esta forma, cuando dicen una letra repetida, no se cuenta como fallo
        List<Character> listaLetrasOcultas = new ArrayList<>();
        for (Character c: palabraOculta.toCharArray()){
            // Solo la pongo en la lista si no lo está ya
            if (!listaLetrasOcultas.contains(c)) listaLetrasOcultas.add(c);
        }
        // listaLetrasJugadas guarda las letras que se han ido jugando.
        List<Character> listaLetrasJugadas = new ArrayList<>();
        int fallos = 0;

        for (char letra : letrasPropuestas.toCharArray()){
            // Si la letra ya ha sido jugada, no hacemos nada
            if (listaLetrasJugadas.contains(letra)){
                continue;
            }
            // Añadimos la letra jugada para ya no volver a comprobarla
            listaLetrasJugadas.add(letra);

            if (listaLetrasOcultas.contains(letra)){
                // si la letra está entre las ocultas, la eliminamos para no volver a procesarla
                listaLetrasOcultas.remove ((Character) letra);
            }else{
                // La letra no está en la palabra oculta
                fallos++;
                // Si llegamos a `numFallos` ya no hace falta continuar
                if (fallos >= numFallos) break;
            }
        }
        if (fallos >= numFallos) return 2; // Ahorcado
        else if (listaLetrasOcultas.isEmpty()) return 1; // Gana
        else return 3; // En proceso
    }
    /*
    Esta versión usa un HashMap para almacenar como clave la letra y como valor, las veces que se repite
     */
    public static int ahorcado2 (int numFallos, String palabraOculta, String letrasPropuestas){
        List<Character>  letras = new ArrayList<>();
        // Convertimos palabraOculta a Mapa para facilitar la búsqueda
        Map<Character, Integer> mapa = new HashMap<>();
        List<Character>  lista = new ArrayList<>();

        int seRepite;
        int fallos = 0;
        for (char letra : palabraOculta.toCharArray()){
            seRepite = mapa.getOrDefault(letra, 0);
            mapa.put(letra, seRepite + 1);
        }
        // Ahora recorremos las letrasPropuestas para comprobar si vaciamos el mapa con
        // la palabra oculta
        for (char letra : letrasPropuestas.toCharArray()){
            if (lista.contains(letra)){
                continue;
            }
            lista.add(letra);
            if (mapa.containsKey(letra)){
                mapa.remove(letra);
            }else{
                fallos++;
                if (fallos >= numFallos) break;
            }
        }
        if (fallos >= numFallos) return 2; // Ahorcado
        else if (mapa.isEmpty()) return 1; // Gana
        else return 3; // En proceso
    }
}
