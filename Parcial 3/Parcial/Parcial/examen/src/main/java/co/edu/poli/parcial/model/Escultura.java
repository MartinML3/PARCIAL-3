package co.edu.poli.parcial.model;

import java.io.Serializable;

/**
 * Clase que representa una escultura dentro del sistema.
 * <p>
 * Extiende la clase {@link Obra} y añade el atributo específico
 * correspondiente al material con el que fue elaborada.
 * </p>
 * <p>
 * Implementa {@link Serializable} para permitir su almacenamiento
 * en archivos junto con el resto de obras.
 * </p>
 * 
 * @author Martin Monroy
 */
public class Escultura extends Obra implements Serializable {

    /** Material con el que está hecha la escultura */
    private String material;

    /**
     * Constructor vacío.
     * <p>
     * Útil en procesos de deserialización o cuando se desea crear el objeto
     * antes de asignar sus valores mediante setters.
     * </p>
     */
    public Escultura() {}

    /**
     * Construye una escultura inicializando todos sus atributos,
     * incluyendo los heredados de {@link Obra}.
     *
     * @param codigo         código único de la obra
     * @param titulo         título de la escultura
     * @param fechaCreacion  fecha en la que fue creada
     * @param dimensiones    dimensiones físicas de la pieza
     * @param artista        artista creador de la obra
     * @param material       material principal utilizado
     */
    public Escultura(String codigo, String titulo, String fechaCreacion,
                     String dimensiones, Artista artista, String material) {
        super(codigo, titulo, fechaCreacion, dimensiones, artista);
        this.material = material;
    }

    /**
     * Obtiene el material de la escultura.
     *
     * @return material utilizado
     */
    public String getMaterial() {
        return material;
    }

    /**
     * Establece un nuevo material para la escultura.
     *
     * @param material nuevo material
     */
    public void setMaterial(String material) {
        this.material = material;
    }

    /**
     * Muestra en consola toda la información de la escultura.
     * <p>
     * Sobrescribe el método {@link Obra#mostrarInformacion()} con
     * un formato adecuado para este tipo específico de obra.
     * </p>
     */
    @Override
    public void mostrarInformacion() {
        System.out.println("\n--- Escultura ---");
        System.out.println("Código: " + getCodigo());
        System.out.println("Título: " + getTitulo());
        System.out.println("Fecha de creación: " + getFechaCreacion());
        System.out.println("Dimensiones: " + getDimensiones());
        System.out.println("Artista: " + getArtista().getNombre());
        System.out.println("Material: " + material);
    }
}
