import java.util.ArrayList;
import java.util.Collections;
import java.util.Scanner;

class Kid implements Comparable<Kid>{
    int bueno, pesoRegalo;
    Kid(int bueno, int pesoRegalo) {
        this.bueno = bueno;
        this.pesoRegalo = pesoRegalo;
    }
    @Override
    public String toString() {
        return bueno + " " + pesoRegalo;
    }
    @Override
    public int compareTo(Kid other){
        if (this.bueno == other.bueno) return this.pesoRegalo - other.pesoRegalo;
        return other.bueno - this.bueno;
    }
}

public class NinosBuenos {

    public static void main(String[] args) {
        ArrayList<Kid> ninos = new ArrayList<>();
        ninos.add(new Kid(90, 100));
        ninos.add(new Kid(90, 80));
        ninos.add(new Kid(80, 100));
        ninos.add(new Kid(70, 90));
        ninos.add(new Kid(70, 80));

        ninos.stream().sorted().forEach(System.out::println);
    }
}
