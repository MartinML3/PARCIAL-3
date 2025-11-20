package co.edu.poli.parcial.model;

import java.io.Serializable;

/**
 * Clase base que representa una obra artística dentro del sistema.
 * <p>
 * Define los atributos generales de cualquier obra: código, título,
 * fecha de creación, dimensiones y el artista responsable.
 * </p>
 * <p>
 * Implementa {@link Serializable} para permitir persistencia en archivos.
 * Servirá como superclase para tipos de obras más específicos.
 * </p>
 * 
 * author Martin Monroy
 */
public class Obra implements Serializable {

    /** Código único de la obra */
    private String codigo;

    /** Título de la obra */
    private String titulo;

    /** Fecha en la que fue creada */
    private String fechaCreacion;

    /** Dimensiones físicas de la obra */
    private String dimensiones;

    /** Artista creador de la obra */
    private Artista artista;

    /**
     * Constructor vacío.
     * <p>
     * Útil cuando se requiere crear la obra primero y luego asignar
     * sus atributos mediante métodos setters.
     * </p>
     */
    public Obra() {}

    /**
     * Constructor que inicializa todos los atributos de la obra.
     *
     * @param codigo        código único de identificación
     * @param titulo        título de la obra
     * @param fechaCreacion fecha en la que fue creada
     * @param dimensiones   tamaño o medidas de la obra
     * @param artista       artista autor de la obra
     */
    public Obra(String codigo, String titulo, String fechaCreacion,
                String dimensiones, Artista artista) {
        this.codigo = codigo;
        this.titulo = titulo;
        this.fechaCreacion = fechaCreacion;
        this.dimensiones = dimensiones;
        this.artista = artista;
    }

    /** @return código único de la obra */
    public String getCodigo() {
        return codigo;
    }

    /** @param codigo nuevo código para la obra */
    public void setCodigo(String codigo) {
        this.codigo = codigo;
    }

    /** @return título de la obra */
    public String getTitulo() {
        return titulo;
    }

    /** @param titulo nuevo título */
    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    /** @return fecha en que fue creada */
    public String getFechaCreacion() {
        return fechaCreacion;
    }

    /** @param fechaCreacion nueva fecha de creación */
    public void setFechaCreacion(String fechaCreacion) {
        this.fechaCreacion = fechaCreacion;
    }

    /** @return dimensiones de la obra */
    public String getDimensiones() {
        return dimensiones;
    }

    /** @param dimensiones nuevas dimensiones */
    public void setDimensiones(String dimensiones) {
        this.dimensiones = dimensiones;
    }

    /** @return artista creador de la obra */
    public Artista getArtista() {
        return artista;
    }

    /** @param artista nuevo artista asociado */
    public void setArtista(Artista artista) {
        this.artista = artista;
    }

    /**
     * Muestra la información general de la obra en consola.
     * <p>
     * Puede ser sobrescrito por clases hijas para agregar
     * detalles específicos según el tipo de obra.
     * </p>
     */
    public void mostrarInformacion() {
        System.out.println("\n--- Obra ---");
        System.out.println("Código: " + codigo);
        System.out.println("Título: " + titulo);
        System.out.println("Fecha de creación: " + fechaCreacion);
        System.out.println("Dimensiones: " + dimensiones);
        System.out.println("Artista: " + artista.getNombre());
    }
}
