import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Scanner;

class Objeto implements Comparable<Objeto> {
    String nombre;
    int valor;
    int peso;
    int id;

    public Objeto(int id, String nombre, int valor, int peso) {
        this.id = id;
        this.nombre = nombre;
        this.valor = valor;
        this.peso = peso;
    }
    @Override
    public int compareTo(Objeto other) {
        //Todo igual, va el sacado antes (cuyo id sea menor)
        if ((this.valor == other.valor) && (this.peso == other.peso)) return (this.id - other.id);
        //Lo ordeno por valor de mayor a menor
        if (this.valor != other.valor) return other.valor - this.valor;
        //Lo ordeno por peso de menor a mayor
        return (this.peso - other.peso);
    }
    @Override
    public String toString(){
        return id + " - " + nombre + " - " + valor + " - " + peso;
    }
}

public class Tutankamon {
    public static void main(String[] args) {
        List<Objeto> inventario = new ArrayList<>();
        int indice = 0;
        inventario.add(new Objeto(indice++, "flecha", 5, 1));
        inventario.add(new Objeto(indice++, "sandalias", 10, 2));
        inventario.add(new Objeto(indice++, "sarcofago", 1000, 1000));
        inventario.add(new Objeto(indice++, "mascara", 1000, 10));
        inventario.add(new Objeto(indice++, "arco", 10, 2));
        inventario.stream().sorted().forEach(System.out::println);
    }

}
