package co.edu.poli.parcial.model;

import java.io.Serializable;

/**
 * Clase que representa a un artista dentro del sistema.
 * <p>
 * Un artista contiene un identificador único, su nombre y su nacionalidad.
 * Esta clase implementa {@link Serializable}, lo que permite que los artistas
 * sean almacenados y recuperados junto con las obras en procesos de
 * serialización.
 * </p>
 */
public class Artista implements Serializable {

    /** Identificador único del artista */
    private String id;

    /** Nombre completo del artista */
    private String nombre;

    /** Nacionalidad del artista */
    private String nacionalidad;

    /**
     * Constructor vacío necesario para procesos de deserialización
     * y para permitir la creación del objeto antes de asignar valores.
     */
    public Artista() {}

    /**
     * Construye un artista con todos sus atributos.
     *
     * @param id            Identificador único del artista
     * @param nombre        Nombre del artista
     * @param nacionalidad  Nacionalidad del artista
     */
    public Artista(String id, String nombre, String nacionalidad) {
        this.id = id;
        this.nombre = nombre;
        this.nacionalidad = nacionalidad;
    }

    /** @return id del artista */
    public String getId() {
        return id;
    }

    /** @param id nuevo identificador del artista */
    public void setId(String id) {
        this.id = id;
    }

    /** @return nombre del artista */
    public String getNombre() {
        return nombre;
    }

    /** @param nombre nuevo nombre del artista */
    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    /** @return nacionalidad del artista */
    public String getNacionalidad() {
        return nacionalidad;
    }

    /** @param nacionalidad nueva nacionalidad del artista */
    public void setNacionalidad(String nacionalidad) {
        this.nacionalidad = nacionalidad;
    }

    /**
     * Retorna el nombre del artista.
     * Es importante sobrescribir este método para que el artista
     * se muestre correctamente en tablas, listas o combos.
     *
     * @return nombre del artista
     */
    @Override
    public String toString() {
        return nombre;
    }
}
