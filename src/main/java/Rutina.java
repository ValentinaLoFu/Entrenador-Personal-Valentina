import java.util.Arrays;

public class Rutina {
    private String nombre;
    private int maxEjercicios;
    private int maxEstiramientos;
    private String[] ejercicios;
    private String[] estiramientos;
    private int numEjercicios;
    private int numEstiramientos;

    public Rutina(String nombre, int maxEjercicios, int maxEstiramientos) {
        // Inicialización de la rutina
        this.nombre = nombre;
        this.maxEjercicios = maxEjercicios;
        this.maxEstiramientos = maxEstiramientos;
        this.ejercicios = new String[maxEjercicios];
        this.estiramientos = new String[maxEstiramientos];
        this.numEjercicios = 0;
        this.numEstiramientos = 0;
    }

    public String getNombre() {
        // Devuelve el nombre de la rutina
        return nombre; // @todo MODIFICAR PARA DEVOLVER EL NOMBRE DE LA RUTINA
    }

    public String[] getEjercicios() {
        // Devuelve los ejercicios de la rutina (array de longitud igual al número de ejercicios actuales)
        return Arrays.copyOf(ejercicios, numEjercicios); // @todo MODIFICAR PARA DEVOLVER LOS EJERCICIOS DE LA RUTINA
    }

    public String[] getEstiramientos() {
        // Devuelve los estiramientos de la rutina (array de longitud igual al número de estiramientos actuales)
        return Arrays.copyOf(estiramientos,numEstiramientos); // @todo MODIFICAR PARA DEVOLVER LOS ESTIRAMIENTOS DE LA RUTINA
    }

    /**
     *
     * @param ejercicio
     * @return
     */

    public boolean agregarEjercicio(String ejercicio) {
        // Añade un ejercicio a la rutina (si está completa, muestra un mensaje de error)
        boolean resultado = false;
        if (!ejerciciosCompletos()) {
            ejercicios[numEjercicios] = ejercicio;
            numEjercicios++;
            resultado = true;
        }
        else {
            System.out.print("No se pueden añadir más ejercicios.\n");
        }
        return resultado; // @todo MODIFICAR PARA DEVOLVER SI SE HA AÑADIDO EL EJERCICIO
    }

    /**
     *
     * @param estiramiento
     * @return
     */
    public boolean agregarEstiramiento(String estiramiento) {
        // Añade un estiramiento a la rutina (si está completa, muestra un mensaje de error)
        boolean resultado = false;
        if (!estiramientosCompletos()) {
            estiramientos[numEstiramientos] = estiramiento;
            numEstiramientos++;
            resultado = true;

        }else {
            System.out.print("No se pueden añadir más estiramientos.\n");
        }

        return resultado; // @todo MODIFICAR PARA DEVOLVER SI SE HA AÑADIDO EL ESTIRAMIENTO
    }

    /**
     *
     * @return
     */

    public boolean ejerciciosCompletos() {
        // Comprueba si la rutina tiene el máximo de ejercicios
        return numEjercicios == maxEjercicios; // @todo MODIFICAR PARA DEVOLVER SI ESTÁN COMPLETOS LOS EJERCICIOS
    }

    public boolean estiramientosCompletos() {
        // Comprueba si la rutina tiene el máximo de estiramientos
        return numEstiramientos == maxEstiramientos; // @todo MODIFICAR PARA DEVOLVER SI ESTÁN COMPLETOS LOS ESTIRAMIENTOS
    }

    public int numEjercicios() {
        // Devuelve el número de ejercicios de la rutina
        return numEjercicios; // @todo MODIFICAR PARA DEVOLVER EL NÚMERO DE EJERCICIOS
    }

    public int numEstiramientos() {
        // Devuelve el número de estiramientos de la rutina
        return numEstiramientos; // @todo MODIFICAR PARA DEVOLVER EL NÚMERO DE ESTIRAMIENTOS
    }

    /**
     *
     * @return
     */

    @Override
    public String toString() {
        // Devuelve una representación en forma de cadena de la rutina, para mostrar por pantalla
        String resultado = "Rutina: " + nombre + "\n";

        resultado += "Ejercicios:\n";
        for (int i = 0; i < numEjercicios; i++) {
            resultado +=  "- " + ejercicios[i] + "\n";
        }
        resultado += "Estiramientos:\n";
        for (int i = 0; i < numEstiramientos; i++) {
            resultado +=  (i+1) + ". " + estiramientos[i] + "\n";
        }
        return resultado; // @todo MODIFICAR PARA DEVOLVER LA CADENA CORRECTA
    }

    public String toRawString() {
        // Devuelve una representación en forma de cadena de la rutina sin formato, para guardar en archivo
        String resultado =  nombre + "\n";
        for (int i = 0; i < numEjercicios; i++) {
            resultado += ejercicios[i] + "\n";
        }
        resultado += "ESTIRAMIENTOS\n";
        for (int i = 0; i < numEstiramientos; i++) {
            resultado +=  estiramientos[i] + "\n";
        }
        resultado += "=====\n";

        return resultado; // @todo MODIFICAR PARA DEVOLVER LA CADENA CORRECTA
    }

    public int getMaxEjercicios() {
        // Devuelve el máximo de ejercicios permitidos en la rutina
        return maxEjercicios; // @todo MODIFICAR PARA DEVOLVER EL MÁXIMO DE EJERCICIOS
    }

    public int getMaxEstiramientos() {
        // Devuelve el máximo de estiramientos permitidos en la rutina
        return maxEstiramientos; // @todo MODIFICAR PARA DEVOLVER EL MÁXIMO DE ESTIRAMIENTOS
    }
}
