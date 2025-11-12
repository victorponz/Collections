import java.io.*;
import java.util.*;

public class CountCountries {

    public static Map<String, Integer> countCountries() throws IOException{
        Map<String, Integer> map = new HashMap<String, Integer>();

        BufferedReader reader = new BufferedReader(new FileReader("resources/files/Colfuturo-Seleccionados.csv"));
        String line;
        String[] splittedLine;
        // La primera línea no nos interesa porque están los nombres de columna
        // Así que la leo pero no hago uso
        reader.readLine();
        while ((line = reader.readLine()) != null) {
            // Dividimos la línea donde los campos están separados por comas
            splittedLine = line.split(",");

            map.put(splittedLine[6], // y el 7º campo del csv guarda el país del alumno
                    map.getOrDefault(splittedLine[6] , 0)  // si no está, se inicia a 0
                    + 1); // Y se suma 1 esté o no esté el país
        }
        reader.close();
        return map;
    }
    /**
     * @param args
     * @throws IOException
     */
    public static void main(String[] args) throws IOException {
        Map<String, Integer> paises = countCountries();
        System.out.println(countCountries().getOrDefault("España", -1));
    }
}
