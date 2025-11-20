package co.edu.poli.parcial.model;

import java.io.Serializable;

/**
 * Clase que representa una pintura dentro del sistema.
 * <p>
 * Extiende a {@link Obra} y agrega el atributo específico
 * correspondiente a la técnica utilizada.
 * </p>
 * <p>
 * Implementa {@link Serializable} para permitir su almacenamiento en archivos.
 * </p>
 *
 * author Martin Monroy
 */
public class Pintura extends Obra implements Serializable {

    /** Técnica artística empleada en la pintura */
    private String tecnica;

    /**
     * Constructor vacío.
     * <p>
     * Útil cuando la pintura se construye primero y luego se
     * configurarán sus atributos mediante setters.
     * </p>
     */
    public Pintura() {}

    /**
     * Constructor que inicializa todos los atributos de la pintura.
     *
     * @param codigo        código único de la pintura
     * @param titulo        título de la obra
     * @param fechaCreacion fecha de creación
     * @param dimensiones   dimensiones físicas
     * @param artista       artista responsable
     * @param tecnica       técnica artística empleada
     */
    public Pintura(String codigo, String titulo, String fechaCreacion,
                   String dimensiones, Artista artista, String tecnica) {
        super(codigo, titulo, fechaCreacion, dimensiones, artista);
        this.tecnica = tecnica;
    }

    /** @return técnica utilizada en la pintura */
    public String getTecnica() {
        return tecnica;
    }

    /** @param tecnica nueva técnica para la pintura */
    public void setTecnica(String tecnica) {
        this.tecnica = tecnica;
    }

    /**
     * Muestra la información completa de la pintura en consola.
     * <p>
     * Sobrescribe el método definido en {@link Obra} para agregar
     * la técnica artística propia de este tipo de obra.
     * </p>
     */
    @Override
    public void mostrarInformacion() {
        System.out.println("\n--- Pintura ---");
        System.out.println("Código: " + getCodigo());
        System.out.println("Título: " + getTitulo());
        System.out.println("Fecha de creación: " + getFechaCreacion());
        System.out.println("Dimensiones: " + getDimensiones());
        System.out.println("Artista: " + getArtista().getNombre());
        System.out.println("Técnica: " + tecnica);
    }
}
