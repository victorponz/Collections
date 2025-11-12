import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

public class PaisCapital {
 public static void main(String[] args) {
     String pais = "";
     Scanner teclado = new Scanner(System.in);
     Map<String, String> capitales = new HashMap<String, String>();
     capitales.put("España", "Madrid");
     capitales.put("Francia", "París");
     capitales.put("Inglaterra", "Londres");
     capitales.put("Italia", "Roma");
     do{
         System.out.println("Introduzca un país (cadena vacía para acabar)");
         pais = teclado.nextLine();
         if (!pais.isEmpty())
             System.out.println(capitales.getOrDefault(pais, "No existe ese país en la base de datos"));
     }while (!pais.isEmpty());
 }
}
