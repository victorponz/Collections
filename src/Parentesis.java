import java.util.LinkedList;

public class Parentesis {

    public static boolean esBalanceado(String cadena){
        boolean balanced;
        LinkedList<Character> cola = new LinkedList<>();
        balanced = true;
        char c;

        for (int i = 0; i < cadena.length(); i++) {
            /*
                La idea es:
                * cada vez que encuentro un signo de apertura, lo añado a la pila
                * cuando encuentro uno de cierre, saco el primero de la pila y compruebo si es la pareja
                del que he sacado. Si no es así, acabo porque está mal
             */

            c = cadena.charAt(i);
            if (c == '{' || c == '[' || c == '(') {
                cola.addLast(c);
            }
            else if (c == ']' || c == '}' || c == ')') {
                if (cola.isEmpty()) {
                    return false;
                }
                else {
                    Character removed = cola.removeLast();
                    switch (c) {
                        case '}':
                            balanced = removed == '{';
                            break;
                        case ')':
                            balanced = removed == '(';
                            break;
                        case ']':
                            balanced = removed == '[';
                            break;
                        default:
                            balanced = false;
                    }
                    if (!balanced)
                        return false;
                }
            }
        }
        // Solo puede estar bien si he eliminado todos los signos de apertura. Podría se
        // que quedara al algún signo de apertura, por ejemplo (){
        return cola.isEmpty();
    }

}
