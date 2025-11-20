package co.edu.poli.parcial.servicios;

import co.edu.poli.parcial.model.Obra;

import java.util.ArrayList;
import java.util.List;

/**
 * Implementación del servicio CRUD para manejar objetos de tipo {@link Obra}.
 * <p>
 * Mantiene una lista interna de obras y delega la persistencia de datos
 * en la clase {@link OperacionArchivo}.
 * </p>
 *
 * author Martin Monroy
 */
public class ImplOperacionCrud implements OperacionCrud {

    /** Lista interna donde se almacenan las obras */
    private List<Obra> lista;

    /** Encargado de las operaciones de lectura/escritura en archivo */
    private OperacionArchivo archivo;

    /**
     * Constructor por defecto.
     * <p>
     * Inicializa la lista de obras y el manejador de archivos.
     * </p>
     */
    public ImplOperacionCrud() {
        lista = new ArrayList<>();
        archivo = new OperacionArchivo();
    }

   
    //  CRUD
   

    /**
     * Agrega una nueva obra a la lista.
     *
     * @param p obra a registrar
     */
    @Override
    public void crear(Obra p) {
        lista.add(p);
    }

    /**
     * Modifica una obra existente buscando su código.
     *
     * @param codigo código de la obra a modificar
     * @param nuevo  objeto actualizado que reemplazará al anterior
     * @return true si se modificó, false si no se encontró
     */
    @Override
    public boolean modificar(String codigo, Obra nuevo) {
        for (int i = 0; i < lista.size(); i++) {
            if (lista.get(i).getCodigo().equalsIgnoreCase(codigo)) {
                lista.set(i, nuevo);
                return true;
            }
        }
        return false;
    }

    /**
     * Elimina una obra mediante su código.
     *
     * @param codigo código de la obra a eliminar
     * @return true si se eliminó, false en caso contrario
     */
    @Override
    public boolean eliminar(String codigo) {
        Obra p = buscarPorCodigo(codigo);
        if (p != null) {
            lista.remove(p);
            return true;
        }
        return false;
    }

    /**
     * Busca una obra según su código.
     *
     * @param codigo código de la obra buscada
     * @return la obra si existe, o null si no se encontró
     */
    @Override
    public Obra buscarPorCodigo(String codigo) {
        for (Obra p : lista) {
            if (p.getCodigo().equalsIgnoreCase(codigo)) return p;
        }
        return null;
    }

    /**
     * Obtiene todas las obras almacenadas.
     *
     * @return lista completa de obras
     */
    @Override
    public List<Obra> listarTodos() {
        return lista;
    }

   
    //  SERIALIZACIÓN / ARCHIVO


    /**
     * Guarda la lista completa de obras en un archivo.
     */
    public void guardarArchivo() {
        archivo.guardarArchivo(lista);
    }

    /**
     * Carga la lista de obras desde un archivo.
     * <p>
     * Si no existe archivo o está vacío, se inicializa una lista nueva.
     * </p>
     */
    public void cargarDesdeArchivo() {
        List<Obra> cargado = archivo.cargarArchivo();
        if (cargado != null) {
            lista = cargado;
        } else {
            lista = new ArrayList<>();
        }
    }
}
