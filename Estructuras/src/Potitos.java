import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class Potitos {

    public static void main(String[] args) {
        List<List<String>> si = new ArrayList<>();
        List<List<String>> no = new ArrayList<>();
        List<String> noGusta = new ArrayList<>();

        List<String> lista;
        lista = new ArrayList<>(Arrays.asList("patata", "maiz", "tomate"));
        si.add(lista);

        lista = new ArrayList<>(Arrays.asList("patata", "puerro", "guisantes", "pollo"));
        no.add(lista);

        lista = new ArrayList<>(Arrays.asList("tomate", "zanahoria", "puerro", "pollo", "calabacin", "arroz"));
        si.add(lista);

        noGusta = noLeGusta(si, no);
        System.out.println(noGusta);

        lista = new ArrayList<>(Arrays.asList("tomate", "zanahoria", "pollo", "calabacin", "arroz"));
        si.clear();
        si.add(lista);

        lista = new ArrayList<>(Arrays.asList("tomate",  "ternera", "puerro"));
        no.clear();
        no.add(lista);

        noGusta = noLeGusta(si, no);
        System.out.println(noGusta);

    }

    public static List<String> noLeGusta(List<List<String>> si, List<List<String>> no){
        for(List<String> lsi : si){
            for(List<String> lno : no){
                lno.removeAll(lsi);
            }
        }
        List<String> res = new ArrayList<>(no).get(0);
        return res;
    }

}
