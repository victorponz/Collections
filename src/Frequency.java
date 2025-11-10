import java.util.*;

public class Frequency {

    public static Map<String, Integer> frequency(String[] words){
        Map<String, Integer> mapa = new HashMap<>();
        Integer freq;

        for(String word : words) {
            mapa.put(word,
                    mapa.getOrDefault(word, 0) // Cogemos el valor de frecuencia o 0 si no existe esa clave
                            + 1); // Y ahora sumamos 1 independientemente de si estaba o no
        }
        return mapa;
    }
    public static void main(String[] args) {
        System.out.println(frequency(new String[]{"uno", "dos"}).toString());
        System.out.println(frequency(new String[]{"uno", "dos", "tres", "dos", "tres", "tres"}).toString());

    }
}
