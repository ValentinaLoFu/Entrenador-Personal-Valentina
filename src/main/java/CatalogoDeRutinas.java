import java.io.*;
import java.nio.charset.StandardCharsets;
import java.util.Locale;

public class CatalogoDeRutinas {
    private Rutina [] rutinas;
    private int numRutinas;


    public CatalogoDeRutinas(int maxRutinasEnCatalogo) {
        // Inicialización del catálogo de rutinas
        rutinas = new Rutina[maxRutinasEnCatalogo];
        numRutinas = 0;
    }

    public boolean agregarRutina(Rutina rutina) {
        // Añade una rutina al catálogo (si está completo, muestra un mensaje de error)
        boolean añadida = false;
        if (rutina == null) {
        } else if (catalogoCompleto()) {
            System.out.println("No se pueden añadir más rutinas. \n");
        } else {
            rutinas[numRutinas] = rutina;
            numRutinas++;
            añadida = true;
        }
        return añadida; // @todo MODIFICAR PARA DEVOLVER SI SE HA AÑADIDO LA RUTINA
    }

    public Rutina[] buscarRutinaPorNombre(String texto) {
        // Busca rutinas cuyo nombre contenga el texto (sin distinguir mayúsculas) y devuelve todas las encontradas
        int n = 0;
        for (int i = 0; i < numRutinas; i++) {
            if (rutinas[i].getNombre().toLowerCase().contains(texto.toLowerCase())) {
                n ++;
            }
        }
        Rutina[] resultado = new Rutina[n];
        int j = 0;
        for (int i = 0; i < numRutinas; i++) {
            if (rutinas[i].getNombre().toLowerCase().contains(texto.toLowerCase())) {
                resultado[j] = rutinas[i];
                j++;
            }
        }

        return resultado; // @todo MODIFICAR PARA DEVOLVER LAS RUTINAS ENCONTRADAS
    }

    public void guardarRutinasEnArchivo(String nombreArchivo) throws IOException {
        // Guarda las rutinas en un archivo de texto
        FileWriter fw = new FileWriter(nombreArchivo, StandardCharsets.UTF_8);
        for (int i = 0; i < numRutinas; i++) {
            fw.write(rutinas[i].toRawString());
        }
        fw.close();
    }

    public void cargarRutinasDeArchivo(String nombreArchivo, int maxEjercicios, int maxEstiramientos) throws IOException {
        // Carga las rutinas desde un archivo de texto y las añade al catálogo
        try (BufferedReader br = new BufferedReader(
                new FileReader(nombreArchivo, StandardCharsets.UTF_8))){
            Rutina rutinaActual = null;
            boolean leyendoEstiramientos = false;
            String linea = br.readLine();
            while (linea != null && !catalogoCompleto()) {
                if (linea.isBlank()) {
                }  else if (rutinaActual == null) {
                    rutinaActual = new Rutina(linea,maxEjercicios,maxEstiramientos);
                    leyendoEstiramientos = false;
                } else if (linea.equals("ESTIRAMIENTOS")) {
                    leyendoEstiramientos = true;
                } else if (linea.equals("=====")) {
                    agregarRutina(rutinaActual);
                    rutinaActual = null;
                } else if (leyendoEstiramientos) {
                    rutinaActual.agregarEstiramiento(linea);
                } else  {
                    rutinaActual.agregarEjercicio(linea);
                }
                linea = br.readLine();
            }
        }

    }

    public boolean catalogoCompleto() {
        // Comprueba si el catálogo de rutinas está completo
        return numRutinas == rutinas.length ; // @todo MODIFICAR PARA DEVOLVER SI ESTÁ COMPLETO
    }

    public int numRutinas() {
        // Devuelve el número de rutinas en el catálogo
        return numRutinas ; // @todo MODIFICAR PARA DEVOLVER EL NÚMERO DE RUTINAS
    }

    public void eliminarRutina(Rutina seleccionada) {
        // Elimina una rutina del catálogo
        int posicion = -1;
        for (int i = 0; i < numRutinas && posicion == -1; i++) {
            if (rutinas[i] == seleccionada) {
                posicion = i;
            }
        }
        if (posicion != -1) {
            for (int i = posicion; i < numRutinas - 1; i++) {
                rutinas[i] = rutinas[i +1];
            }
            numRutinas--;
            rutinas[numRutinas] = null;
        }
    }
}
