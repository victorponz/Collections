import java.io.*;
import java.util.*;

public class CountCountries {

    public static Map<String, Integer> countCountries() throws IOException{
        Map<String, Integer> map = new HashMap<String, Integer>();

        BufferedReader reader = new BufferedReader(new FileReader("resources/files/Colfuturo-Seleccionados.csv"));
        String line;
        String[] splittedLine;
        StringBuffer sb = new StringBuffer();
        //La primera línea no nos interesa porque están los nombres de columna
        line = reader.readLine();
        while ((line = reader.readLine()) != null) {
            splittedLine = line.split(",");
            //el 7º del csv guarda el país del alumno   
            map.put(splittedLine[6], map.getOrDefault(splittedLine[6] , 0) + 1);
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
