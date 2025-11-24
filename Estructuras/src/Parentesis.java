import java.util.LinkedList;
import java.util.Stack;

public class Parentesis {

    public static boolean esBalanceado(String cadena){
        boolean balanced;
        Stack<Character> cola = new Stack<>();
        char c;
        for (int i = 0; i < cadena.length(); i++) {

            /*
                La idea es:
                * cada vez que encuentro un signo de apertura, lo añado a la pila sin más
                * cuando encuentro uno de cierre, saco el primero de la pila (que es el último metido)
                  compruebo si es la pareja del que he sacado. Si no es así, acabo porque está mal
             */
            c = cadena.charAt(i);
            if (c == '{' || c == '[' || c == '(') {
                cola.push(c);
            }else if (c == ']') {
                if (cola.isEmpty()) {
                    return false;
                }
                if (cola.pop() != '[') {
                    return false;
                }
            }else if(c == '}'){
                if (cola.isEmpty()) {
                    return false;
                }
                if (cola.pop() != '{') {
                    return false;
                }
            }else if(c == ')'){
                if (cola.isEmpty()) {
                    return false;
                }
                if (cola.pop() != '(') {
                    return false;
                }
            }

        }
        // Solo puede estar bien si he eliminado todos los signos de apertura. Podría ser
        // que quedara al algún signo de apertura, por ejemplo (){
        return cola.isEmpty();
    }

}
