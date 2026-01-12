import java.util.*;

class Localidad implements Comparable<Localidad>{
    int invertido, ganado;
    Localidad(int invertido, int ganado){
        this.invertido = invertido;
        this.ganado = ganado;
    }
    @Override
    public String toString() {
        return invertido + " " + ganado;
    }
    @Override
    public int compareTo(Localidad other){
        if (this.invertido == other.invertido) return other.ganado - this.ganado;
        return other.invertido - this.invertido;
    }
}

public class JusticiaLoteria {

    private static boolean justicia(ArrayList<Localidad> listaLocalidades){
        boolean justo = true;

        Collections.sort(listaLocalidades);

        for (int i = 0; i < listaLocalidades.size() - 1; i++) {
            Localidad actual = listaLocalidades.get(i);
            Localidad next   = listaLocalidades.get(i + 1);
            if (actual.invertido == next.invertido)
                //Si ha invertido lo mismo que el siguiente, debe haber ganado más o lo mismo que el siguiente
                justo = (actual.ganado >= next.ganado);
            else //Como ha invertido más (porque está ordenado de mayor a menor) debe haber ganado más.
                justo = (actual.ganado > next.ganado);
            // En el momento que no sea justo, ya podemos acabar
            if (!justo) break;
        }
        return justo;
    }
    public static void main(String[] args) {

        ArrayList<Localidad> localidades = new ArrayList<>();
        localidades.add(new Localidad(9, 4));
        localidades.add(new Localidad(10, 6));
        localidades.add(new Localidad(9, 5));
        localidades.add(new Localidad(1, 3));
        if (justicia(localidades))
            System.out.println("SÍ");
        else
            System.out.println("NO");

        localidades = new ArrayList<>();
        localidades.add(new Localidad(10, 5));
        localidades.add(new Localidad(20, 5));
        localidades.add(new Localidad(30, 5));
        if (justicia(localidades))
            System.out.println("SÍ");
        else
            System.out.println("NO");
    }
}
