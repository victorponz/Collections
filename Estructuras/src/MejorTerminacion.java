import java.util.Map;
import java.util.HashMap;

public class MejorTerminacion {
    public static void main(String[] args) {
        System.out.println(terminaciones(new String[]{"00004", "03847", "39804"}).toString());
        System.out.println(terminaciones(new String[]{"58975", "25894", "52985", "98598"}).toString());
    }

    public static Map<Character, Integer> terminaciones(String[] boletos) {
        Map<Character, Integer> terminaciones = new HashMap<>();
        char terminacion;
        for (String boleto : boletos) {
            //Convertimos el carácter a Integer
            terminacion = boleto.charAt(4); // Me quedo con el último carácter (suponemos que siempre tienen 5 números)
            // Si la terminación todavía no existe, la iniciamos a 0 y luego sumamos 1 tanto si
            // existe como si no
            terminaciones.put(terminacion,
                            terminaciones.getOrDefault(terminacion, 0) // cuántas hay ya o 0 Por defecto
                            + 1); // aumentamos en 1 en todo caso
            /*
            El código de arriba equivale a este, así que usa el que quieras
            Integer cuantos = terminaciones.get(terminacion);
            if (cuantos == null){
                terminaciones.put(terminacion, 1);
            }else{
                terminaciones.put(terminacion, cuantos + 1);
            }
             */
        }

        return terminaciones;
    }
}
