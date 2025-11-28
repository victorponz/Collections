import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.stream.Collectors;

public class Varios {
    public static boolean mayorDeCinco(int numero) {
        return numero > 5;
    }
    public static void main(String[] args) {
        List<Integer> numeros = new ArrayList<>(List.of(25, 2, 20, -1, -5));

        Long mayoresDeCinco = numeros.stream()
                    .filter(Varios::mayorDeCinco) // Equivale a filter(n -> n > 5)
                    .count();
        System.out.printf("Los mayores de cinco son %d%n", mayoresDeCinco);

        // *********************************************************************
        // Vamos a duplicar el valor de los elementos positivos de un `ArrayList`
        // *********************************************************************
        List<Integer> duplicada = numeros.stream()
                .filter(n -> n > 0)
                .map(n -> 2 * n)
                .toList();

        System.out.println(duplicada.toString());

        // *********************************************************************
        // Vamos a poner en mayúsculas el valor de los elementos y, después
        // sacar elementos únicos, es decir, los distintos
        // *********************************************************************
        List<String> names = new ArrayList<>(List.of("Ana", "luis", "ANA", "María"));

        List<String> normalized = names.stream()
                .map(String::toUpperCase)        // Transforma en mayúsculas
                .distinct()                      // Extrae elementos únicos
                .toList();                       // Devolvemos la lista

        System.out.println(normalized);

        // *********************************************************************
        // Vamos a sacar la media de los elementos pares
        // *********************************************************************
        numeros.clear();
        numeros.add(25);
        numeros.add(2);
        numeros.add(20);
        numeros.add(23);
        double media = numeros.stream()
                .filter(n -> n % 2 == 0) // Sólo los pares.
                .mapToInt(Integer::valueOf) // Se debe convertir a un IntStream para que tenga el método average
                .average().getAsDouble();
        System.out.printf("La media es: %f%n", media);

        
    }
}
