import java.util.LinkedList;
import java.util.Queue;
import java.util.Stack;

public class EvaluarExpresion {

    public static int evaluarExpresion(String expresionAritmetica) {
        String[] expresion = expresionAritmetica.split(" ");
        Stack<Integer> pila = new Stack<>();
        int n1, n2;

        for (int i = 0; i < expresion.length; i++) {
            switch (expresion[i]) {
                case "+":
                    // Saco los dos últimos y guardo el resultado en la pila
                    n2 = pila.pop();
                    n1 = pila.pop();
                    pila.push(n1 + n2);
                    break;
                case "-":
                    // Saco los dos últimos y guardo el resultado en la pila
                    n2 = pila.pop();
                    n1 = pila.pop();
                    pila.push(n1 - n2);
                    break;
                case "/":
                        // Saco los dos últimos e intento hacer la división
                        // Si va todo bien, apilo el resultado
                        n2 = pila.pop();
                        n1 = pila.pop();
                        // Suponemos que n2 NO es 0
                        pila.push(n1 / n2);
                    break;
                case "*":
                    // Saco los dos últimos y guardo la multiplicación
                    n2 = pila.pop();
                    n1 = pila.pop();
                    pila.push(n1 * n2);
                    break;
                default:
                    // En este caso, es un número y lo apilo
                    int num = Integer.parseInt(expresion[i]);
                    pila.push(num);
                    break;
            }
        }
        return pila.pop();
    }
}
