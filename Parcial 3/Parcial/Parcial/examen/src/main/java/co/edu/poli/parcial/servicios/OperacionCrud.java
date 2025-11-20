package co.edu.poli.parcial.servicios;

import co.edu.poli.parcial.model.Obra;
import java.util.List;

/**
 * Interfaz que define las operaciones CRUD para gestionar objetos {@link Obra}.
 * <p>
 * Las clases que implementen esta interfaz deberán proporcionar la lógica
 * para crear, buscar, listar, modificar y eliminar obras.
 * </p>
 *
 * author Martin Monroy
 */
public interface OperacionCrud {

    /**
     * Registra una nueva obra en el sistema.
     *
     * @param p obra a crear
     */
    void crear(Obra p);

    /**
     * Busca una obra por su código único.
     *
     * @param codigo código de la obra buscada
     * @return la obra encontrada, o null si no existe
     */
    Obra buscarPorCodigo(String codigo);

    /**
     * Retorna una lista con todas las obras registradas.
     *
     * @return lista completa de obras
     */
    List<Obra> listarTodos();

    /**
     * Modifica una obra existente identificada por su código.
     *
     * @param codigo código de la obra a modificar
     * @param nuevo  objeto actualizado
     * @return true si la modificación fue exitosa, false si no se encontró
     */
    boolean modificar(String codigo, Obra nuevo);

    /**
     * Elimina una obra del sistema según su código.
     *
     * @param codigo código de la obra a eliminar
     * @return true si se eliminó correctamente, false si no se encontró
     */
    boolean eliminar(String codigo);
}
