import java.util.Scanner;

/**
 * Clase con métodos de utilidad para la entrada de datos por teclado y el manejo de días de la semana.
 * @author Valentina Lozano
 * @version 1.0
 */
public class Utilidades {
    /**
     *
     * @param teclado scanner con el que se lee la entrada
     * @param s mensaje que se muestra antes de leer
     * @return la cadena introducida por el usuario
     */

    public static String leerCadena(Scanner teclado, String s) {
        // Muestra un mensaje y lee una cadena (línea completa) por teclado
        System.out.print(s);
        return teclado.nextLine(); // @todo MODIFICAR PARA DEVOLVER LA CADENA LEÍDA
    }

    public static int leerNumero(Scanner teclado, String mensaje, int minimo, int maximo) {
        // Muestra un mensaje y lee un número por teclado (si no es un número o está fuera de rango, vuelve a
        // solicitarlo)
        int resultado = minimo - 1;
        boolean valido = false;
        while (!valido) {
            String linea = leerCadena(teclado, mensaje);
            try {
                resultado = Integer.parseInt(linea.trim());
                valido = resultado >= minimo && resultado <= maximo;
            } catch (NumberFormatException _) {

            }

        }

        return resultado; // @todo MODIFICAR PARA DEVOLVER EL NÚMERO LEÍDO
    }

    public static int leerDiaDeLaSemana(Scanner teclado, String mensaje) {
        // Muestra un mensaje, lee un día de la semana por teclado (L, M, X, J, V, S, D) y devuelve su posición
        // dentro de la semana (0-6). Si la entrada no es válida, vuelve a solicitarla
        String dia =  leerCadena(teclado, mensaje);
        while (diaSemanaAPosicion(dia) == -1){
            dia = leerCadena(teclado, mensaje);

        }
        return diaSemanaAPosicion(dia); // @todo MODIFICAR PARA DEVOLVER EL DÍA DE LA SEMANA LEÍDO
    }

    public static int diaSemanaAPosicion(String dia) {
        // Devuelve la posición de un día de la semana (L, M, X, J, V, S, D) dentro de la semana (0-6),
        // o -1 si no es un día válido
        int resultado = -1;
        if (dia != null && dia.length() == 1) {
            String [] dias = {"L", "M", "X", "J", "V", "S", "D"};

            int i = 0;
            while (i < dias.length && resultado == -1) {
                if (dias[i].equalsIgnoreCase(dia)) {
                    resultado = i;
                }
                i++;
            }
        }
        return resultado; // @todo MODIFICAR PARA DEVOLVER LA POSICIÓN DEL DÍA DE LA SEMANA
    }

    public static String posicionADiaSemana(int pos) {
        // Devuelve el día de la semana (Lunes, Martes, Miércoles, Jueves, Viernes, Sábado, Domingo)
        // correspondiente a una posición dentro de la semana (0-6), o "Desconocido" si no es válida
        String [] dias = {"Lunes", "Martes", "Miércoles", "Jueves", "Viernes", "Sábado", "Domingo"};
        String resultado= "Desconocido";
        if (pos >= 0 && pos <= 6){
            resultado = dias[pos];
        }
        return resultado; // @todo MODIFICAR PARA DEVOLVER EL DÍA DE LA SEMANA
    }
}
