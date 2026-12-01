import java.util.*;

public class ConsejoEscolar {
    public static void main(String[] args) {
        List<String> votos = new ArrayList<>(List.of("Laura", "pablo", " LAURA", "Iván", "Pablo ", "laura", "iván", "Nerea", "pablo", "Laura"));

        System.out.println(recuento(votos));
    }
    public static String recuento(List<String>  votos){
        Map<String, Integer> recuento = new LinkedHashMap<>();
        String nombre;
        for (String v: votos){
            //Quitamos los espacios en blancos, lo convertimos a mayúsculas y nos quedamos con la primera letra
            //luego le añadimos el resto de letras en minúsculas
            nombre = v.trim().toUpperCase().charAt(0)+ v.trim().toLowerCase().substring(1);
            //Añadimos el voto
            recuento.put(nombre, recuento.getOrDefault(nombre, 0) + 1);
        }
        // Sacar el que ha ganado;
        String ganador = "";
        int maximo = -1;
        // Nos recorremos las claves y los valores
        for(Map.Entry<String, Integer> e: recuento.entrySet()){
            if (e.getValue() > maximo){
                maximo = e.getValue();
                ganador = e.getKey();
            }
        }
        return ganador;
    }

}
