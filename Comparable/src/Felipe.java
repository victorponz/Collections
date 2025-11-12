import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedList;
import java.util.Scanner;
import java.util.List;

class Tarea implements Comparable<Tarea>{
    private int prioridad;
    private int duracion;

    public int getPrioridad() {
        return prioridad;
    }

    public void setPrioridad(int prioridad) {
        this.prioridad = prioridad;
    }

    public int getDuracion() {
        return duracion;
    }

    public void setDuracion(int duracion) {
        this.duracion = duracion;
    }


    Tarea(int p, int d) {
        this.prioridad = p;
        this.duracion = d;
    }

    @Override
    public String toString(){

        return this.prioridad + " " + this.duracion;
    }
    @Override
    public int compareTo(Tarea other){
        if (this.prioridad == other.prioridad) return this.duracion - other.duracion;

        return other.prioridad - this.prioridad;
    }
}

public class Felipe {
    private static String ordenar(List<Tarea> tareas){
        StringBuilder sb = new StringBuilder();
        Collections.sort(tareas);
        for (Tarea t:tareas) {
            sb.append(t).append("\n");
        }
     
        return sb.toString();
    }

    public static void main(String[] args) {
        List<Tarea>  tareas = new ArrayList<>();
        Tarea t1 = new Tarea(1, 6);

        tareas.add(t1);

        Tarea t2 = new Tarea(2, 4);
        tareas.add(t2);
        tareas.add(new Tarea(3, 5));
        //System.out.println(ordenar(tareas));

        //tareas = new ArrayList<>();
        tareas.add(new Tarea(30, 7));
        tareas.add((new Tarea(30, 2)));
        System.out.println(ordenar(tareas));
    }
    public static void mainAceptaElReto(String[] args) {

        final Scanner s = new Scanner(System.in);

        List<Tarea> tareas = new ArrayList<>();

        while (true) {
            int n = s.nextInt();
            if (n == 0) break;
            for (int i = 0; i < n; i++) {
                tareas.add(new Tarea(s.nextInt(), s.nextInt()));
            }
            System.out.println(ordenar(tareas));
            System.out.println("---");
            tareas.clear();
        }

    }

}
