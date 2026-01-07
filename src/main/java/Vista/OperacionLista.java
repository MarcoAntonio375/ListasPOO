
package Vista;

import java.util.List;



public class OperacionLista {

    public static String multiplicacionInversa(List<Integer> lista1, List<Integer> lista2) {

        StringBuilder resultado = new StringBuilder();
        int j = lista2.size() - 1;

        for (int i = 0; i < lista1.size(); i++) {

            int producto = lista1.get(i) * lista2.get(j);

            resultado.append(lista1.get(i))
                     .append(" x ")
                     .append(lista2.get(j))
                     .append(" = ")
                     .append(producto)
                     .append(" ? ");

            // Múltiplo de 2
            if (producto % 2 == 0) {
                resultado.append("Múltiplo de 2");
            } else {
                resultado.append("No es múltiplo de 2");
            }

            // Número primo
            if (esPrimo(producto)) {
                resultado.append(" y es Primo");
            } else {
                resultado.append(" y No es Primo");
            }

            resultado.append("\n");
            j--;
        }

        return resultado.toString();
    }

    private static boolean esPrimo(int numero) {

        if (numero <= 1) return false;

        for (int i = 2; i <= Math.sqrt(numero); i++) {
            if (numero % i == 0) {
                return false;
            }
        }
        return true;
    }
}


