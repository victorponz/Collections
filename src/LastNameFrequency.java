import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.*;


public class LastNameFrequency {

    public static Map<String, Integer> frequency() throws IOException {
        Map<String, Integer> map = new HashMap<String, Integer>();
        BufferedReader reader = null;
        int value;
        String line;
        String[] elements;
        String cuantos;

        reader = new BufferedReader(new FileReader("resources/files/LastnameFrequencies.csv"));
        while ((line = reader.readLine()) != null) {
            // Cogemos la línea y comprobamos si al dividirla por `,` paracen exactamente 2 campos.
            // Hay algunas líneas que están mal formateada
            elements = line.split(",");
            if (elements.length == 2) {
                //Hemos de quitar los puntos de los números.
                //Por ejemplo, 1.482.036 se debe convertir en 1482036 ya que los números se escriben sin puntos
                cuantos = elements[1].replaceAll("\\.", "");
                value = Integer.parseInt(cuantos);
                map.put(elements[0], value);
            }
        }
        reader.close();
        return map;
    }

    public static void main(String[] args) throws IOException {
        Map<String, Integer> map = frequency();
        System.out.println(map.get("PONZ"));
        System.out.println(map.get("MARTINEZ"));
        System.out.println(map.get("ALONSO"));

    }
}