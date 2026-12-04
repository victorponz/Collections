import java.util.*;

public class Ahorcado {
    public static void main(String[] args) {
        int numFallos = 0;
        int result;
        List<String> palabrasJugadas = new ArrayList<>();
        String palabraPropuesta = "";
        Scanner sc = new Scanner(System.in);
        while (numFallos <= 4){
            palabraPropuesta += sc.nextLine();
            if (!palabrasJugadas.contains(palabraPropuesta)){
                palabrasJugadas.add(palabraPropuesta    );
                result = ahorcado(4,  "hola", palabraPropuesta);
                if (result == 4){
                    numFallos++;
                }
            }

            System.out.println(numFallos);
        }
        //System.out.println(ahorcado(7, "hola", "halo"));
    }
    /*
    Esta versión hace uso de ArrayList para almacenar las letras de la palabra
     */
    public static int ahorcado(int maxFallos, String palabraOculta, String letrasPropuestas){
        // letrasOcultas contiene los caracteres de palabraOculta pero sin repetir ninguna.
        // De esta forma, cuando dicen una letra repetida, no se cuenta como fallo
        List<Character> letrasOcultas = new ArrayList<>();
        for (Character c: palabraOculta.toCharArray()){
            // Solo la pongo en la lista si no lo está ya
            if (!letrasOcultas.contains(c)) letrasOcultas.add(c);
        }
        // Al acabar el `for`, `letrasOcultas` tendrá las letras sin repetir ninguna
        /*
        También se hubiera podido utilizar un Set, que es un tipo de estructura que no almacena duplicados
        Set<Character> letrasOcultasSet = new HashSet<>();
        for (Character c: palabraOculta.toCharArray()){
            letrasOcultasSet.add(c);
        }
         */

        // letrasJugadas guardará las letras que se han ido jugando
        List<Character> letrasJugadas = new ArrayList<>();

        //Esta variable sumará 1 cuando la letra propuesta no esté en `letrasOcultas`
        int fallos = 0;

        for (char letra : letrasPropuestas.toCharArray()){
            // Si la letra ya ha sido jugada, no hacemos nada
            if (letrasJugadas.contains(letra)){
                continue;
            }
            // Añadimos la letra jugada para ya no volver a comprobarla
            letrasJugadas.add(letra);

            if (letrasOcultas.contains(letra)){
                // si la letra está entre las ocultas, la eliminamos para no volver a procesarla
                letrasOcultas.remove ((Character) letra);
            }else{
                // La letra no está en la palabra oculta
                fallos++;
                // Si llegamos a `numFallos` ya no hace falta continuar
                if (fallos >= maxFallos){
                    return 2;
                }else{
                    return 4;
                }
            }
        }
        if (letrasOcultas.isEmpty()) return 1; // Gana
        else return 3; // En proceso
    }
    /*
    Esta versión usa un HashMap para almacenar como clave la letra y como valor, las veces que se repite
     */
    public static int ahorcado2 (int numFallos, String palabraOculta, String letrasPropuestas){
        List<Character>  letras = new ArrayList<>();
        // Convertimos palabraOculta a Mapa para facilitar la búsqueda
        Map<Character, Integer> mapa = new HashMap<>();
        List<Character>  letrasJugadas = new ArrayList<>();

        int seRepite;
        int fallos = 0;
        // Creamos un mapa con clave la letra y como valor cuántas veces se repite,
        // aunque este último dato realmente no importa.
        for (char letra : palabraOculta.toCharArray()){
            seRepite = mapa.getOrDefault(letra, 0);
            mapa.put(letra, seRepite + 1);
        }
        // El mapa tiene todas las letras sin repetir ninguna

        // Ahora recorremos las letrasPropuestas para comprobar si vaciamos el mapa con
        // la palabra oculta
        for (char letra : letrasPropuestas.toCharArray()){
            if (letrasJugadas.contains(letra)){
                continue;
            }
            letrasJugadas.add(letra);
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
