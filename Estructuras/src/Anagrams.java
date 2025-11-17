import java.io.*;
import java.util.*;

public class Anagrams {
    public static void main(String[] args) throws IOException {
        String res = anagrams(4);
        System.out.println(res);
    }

    public static String anagrams(int minGroupSize) throws IOException{
        StringBuilder sb = new StringBuilder();

        // En este mapa guardamos como clave la palabra ordenada y como valor una lista
        // con todas las palabras que ordenadas son iguales
        Map<String, List<String>> m = new HashMap<>();

        BufferedReader reader = null;
        reader = new BufferedReader(new FileReader("resources/files/spanish-dict.txt"));
        String word;

        //Leemos el archivo línea a línea
        while ((word = reader.readLine()) != null) {
            // Ordenamos la palabra
            String alpha = ordenar(word);
            // La buscamos y si no existe inicializamos la lista de palabras
            List<String> l = m.getOrDefault(alpha, new ArrayList<>());
            // Independientemente de que exista o no, añadimos la palabra a la lista de anagramas
            l.add(word);
            if (word.equals("mala")){
                System.out.println("mala");
            }
            // Y no nos olvidemos de actualizar la lista en el mapa
            m.put(alpha, l);
        }

        // Recorremos el mapa y sólo imprimimos si tiene más o igual caracteres que `minGroupSize`
        for (List<String> l : m.values())
            if (l.size() >= minGroupSize)
                sb.append(l.size()).append(": ").append(l).append("\n");

        return sb.toString();
    }
    private static String ordenar(String s) {
        char[] a = s.toCharArray();
        Arrays.sort(a);
        return new String(a);
    }

}