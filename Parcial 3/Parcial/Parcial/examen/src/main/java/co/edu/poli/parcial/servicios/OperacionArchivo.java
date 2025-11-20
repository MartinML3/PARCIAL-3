package co.edu.poli.parcial.servicios;

import co.edu.poli.parcial.model.Obra;

import java.io.*;
import java.util.ArrayList;
import java.util.List;

/**
 * Clase encargada de manejar la persistencia de datos en archivo.
 * <p>
 * Permite guardar y cargar listas de objetos {@link Obra}
 * utilizando serialización binaria.
 * </p>
 *
 * author Martin Monroy
 */
public class OperacionArchivo {

    /** Nombre del archivo donde se almacenan los datos */
    private final String archivo = "data.dat";

    /**
     * Guarda la lista completa de obras en un archivo .dat utilizando
     * {@link ObjectOutputStream}.
     *
     * @param lista lista de objetos {@link Obra} a guardar
     */
    public void guardarArchivo(List<Obra> lista) {
        try (ObjectOutputStream oos =
                     new ObjectOutputStream(new FileOutputStream(archivo))) {

            oos.writeObject(lista);
            System.out.println("Archivo guardado correctamente.");

        } catch (IOException e) {
            System.out.println("Error al guardar: " + e.getMessage());
        }
    }

    /**
     * Carga la lista de obras desde el archivo .dat si existe.
     * <p>
     * Si el archivo no está presente, devuelve una lista vacía.
     * También se maneja cualquier error de lectura o casting.
     * </p>
     *
     * @return una lista de {@link Obra} cargada desde archivo,
     *         o una lista vacía si el archivo no existe o ocurre un error
     */
    @SuppressWarnings("unchecked")
    public List<Obra> cargarArchivo() {

        File f = new File(archivo);

        // Si el archivo no existe, no es un error: simplemente no hay datos previos.
        if (!f.exists()) {
            System.out.println("No existe data.dat, se creará al guardar.");
            return new ArrayList<>();
        }

        try (ObjectInputStream ois =
                     new ObjectInputStream(new FileInputStream(archivo))) {

            System.out.println("Datos cargados correctamente.");
            return (ArrayList<Obra>) ois.readObject();

        } catch (Exception e) {
            System.out.println("Error al cargar datos: " + e.getMessage());
            return new ArrayList<>();
        }
    }
}
