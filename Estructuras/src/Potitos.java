import java.util.*;

/**
 * https://aceptaelreto.com/problem/statement.php?id=185&cat=21
 */
public class Potitos {

    public static void main(String[] args) {
        // La lista `si` guarda las listas de alimentos que le gustan (puede haber más de una lista, si no
        // haríamos solo un ArrayList)
        List<List<String>> si = new ArrayList<>();
        // La lista `no` guarda las listas de los alimentos que no le gustan. Igual que antes, puede haber
        // más de una lista
        List<List<String>> no = new ArrayList<>();
        // En este Set guardamos el resultado. Debe contener todos los alimentos de la lista `no` que
        // no están en la lista `si` y, como es un set de Strings, no guardará duplicados
        Set<String> noGusta;

        // Preparación de los datos
        List<String> lista;
        lista = new ArrayList<>(Arrays.asList("patata", "maiz", "tomate"));
        si.add(lista);

        lista = new ArrayList<>(Arrays.asList("patata", "puerro", "guisantes", "pollo"));
        no.add(lista);

        lista = new ArrayList<>(Arrays.asList("tomate", "zanahoria", "puerro", "pollo", "calabacin", "arroz"));
        si.add(lista);

        noGusta = noLeGusta(si, no);
        System.out.println(noGusta);

        // Empezar de nuevo con otras listas
        si.clear();
        no.clear();

        lista = new ArrayList<>(Arrays.asList("tomate", "zanahoria", "pollo", "calabacin", "arroz"));
        si.add(lista);

        lista = new ArrayList<>(Arrays.asList("tomate",  "ternera", "puerro"));
        no.add(lista);

        lista = new ArrayList<>(Arrays.asList("tomate",  "pollo", "calabacin", "ternera"));
        no.add(lista);

        noGusta = noLeGusta(si, no);
        System.out.println(noGusta);
    }


    public static Set<String> noLeGusta(List<List<String>> si, List<List<String>> no){
        // Para cada lista de elementos que SÍ que le gustan
        for(List<String> lsi : si){
            for(List<String> lno : no){
                // Le quitamos todos de los que NO le gustan
                lno.removeAll(lsi);
            }
        }

        Set<String> set = new HashSet<>();
        for(List<String> lno : no){
            // Para cada lista de alimentos que NO le gustan los añadimos todos
            // al set, lo que hará que no haya duplicados
            set.addAll(lno);
        }
        return set;
    }

}
