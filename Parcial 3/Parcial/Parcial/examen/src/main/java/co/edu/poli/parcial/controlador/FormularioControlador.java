/*
 * Autor: Martin Monroy
 * Descripción: Controlador JavaFX para la gestión de obras de arte.
  * <p>Este controlador gestiona la interacción completa entre la interfaz gráfica y
 * la lógica del modelo. Cada método está diseñado para responder a acciones del
 * usuario como crear, buscar, modificar, eliminar y persistir obras de arte.</p>
 */

package co.edu.poli.parcial.controlador;

import co.edu.poli.parcial.model.*;
import javafx.beans.property.SimpleStringProperty;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;

import java.io.*;
import java.util.List;

/**
 * Controlador del formulario principal que permite crear, listar,
 * buscar, modificar y eliminar objetos de tipo {@link Obra}.
 * También soporta serialización y deserialización de datos.
 *
 * <p>Autor: <b>Martin Monroy</b></p>
 */
public class FormularioControlador {

    // ----- CAMPOS DEL FORMULARIO -----
    /** Campo del código de la obra */
    @FXML private TextField txtCodigo;
    /** Campo del título de la obra */
    @FXML private TextField txtTitulo;
    /** Campo del año o fecha de creación */
    @FXML private TextField txtAnio;
    /** Campo de dimensiones o duración */
    @FXML private TextField txtDuracion;
    /** Campo del nombre del artista */
    @FXML private TextField txtDirector;
    /** Campo exclusivo para técnica (pintura) */
    @FXML private TextField txtGenero;
    /** Campo exclusivo para material (escultura) */
    @FXML private TextField txtTemporadas;
    /** Combo para seleccionar tipo de obra */
    @FXML private ComboBox<String> cmbTipo;

    // ----- TABLA -----
    @FXML private TableView<Obra> tabla;
    @FXML private TableColumn<Obra, String> colCodigo;
    @FXML private TableColumn<Obra, String> colTitulo;
    @FXML private TableColumn<Obra, String> colAnio;
    @FXML private TableColumn<Obra, String> colDirector;
    @FXML private TableColumn<Obra, String> colTipo;
    @FXML private TableColumn<Obra, String> colExtra;

    // ----- LISTA -----
    /** Lista observable que almacena todas las obras */
    private final ObservableList<Obra> lista = FXCollections.observableArrayList();


    
    //                          INITIALIZE
    
    /**
     * Inicializa el controlador configurando el ComboBox, las columnas de la tabla
     * y enlazando cada columna con sus propiedades mediante <code>SimpleStringProperty</code>,
     * lo que permite que la tabla actualice automáticamente los valores mostrados.
     * y asignando la lista observable.
     */
    @FXML
    public void initialize() {

        cmbTipo.setItems(FXCollections.observableArrayList("Pintura", "Escultura"));

        colCodigo.setCellValueFactory(c -> new SimpleStringProperty(c.getValue().getCodigo()));
        colTitulo.setCellValueFactory(c -> new SimpleStringProperty(c.getValue().getTitulo()));
        colAnio.setCellValueFactory(c -> new SimpleStringProperty(c.getValue().getFechaCreacion()));

        colDirector.setCellValueFactory(c ->
                new SimpleStringProperty(c.getValue().getArtista().getNombre())
        );

        colTipo.setCellValueFactory(c ->
                new SimpleStringProperty(c.getValue().getClass().getSimpleName())
        );

        colExtra.setCellValueFactory(c -> {
            if (c.getValue() instanceof Pintura)
                return new SimpleStringProperty(((Pintura)c.getValue()).getTecnica());
            else
                return new SimpleStringProperty(((Escultura)c.getValue()).getMaterial());
        });

        tabla.setItems(lista);
    }


   
    //                           CREAR
  
    /**
     * Crea una nueva obra según los datos ingresados en el formulario y el tipo seleccionado.
     * Este método construye dinámicamente un objeto <code>Pintura</code> o <code>Escultura</code>
     * dependiendo del valor escogido en el ComboBox. Además, asegura que un artista sea
     * creado por cada obra, generando su código automáticamente usando el código de la obra.
     */
    @FXML
    public void accionCrear() {

        String codigo = txtCodigo.getText();
        String titulo = txtTitulo.getText();
        String fecha = txtAnio.getText();
        String dimensiones = txtDuracion.getText();
        String artistaNombre = txtDirector.getText();
        String tipo = cmbTipo.getValue();

        Artista artista = new Artista("A-" + codigo, artistaNombre, "");

        Obra obra;

        if ("Pintura".equals(tipo)) {
            obra = new Pintura(codigo, titulo, fecha, dimensiones, artista, txtGenero.getText());

        } else if ("Escultura".equals(tipo)) {
            obra = new Escultura(codigo, titulo, fecha, dimensiones, artista, txtTemporadas.getText());

        } else {
            mostrarAlerta("Debe seleccionar un tipo");
            return;
        }

        lista.add(obra);
        limpiarCampos();
    }


    
    //                           BUSCAR
   
    /**
     * Busca una obra por código y la carga en el formulario si existe.
     * La búsqueda se realiza de forma secuencial en la lista observable. Si la obra se
     * encuentra, se rellenan todos los campos del formulario con sus datos, incluyendo
     * comportamiento específico según si es una pintura o escultura.
     */
    @FXML
    public void accionBuscar() {
        String codigo = txtCodigo.getText();

        for (Obra o : lista) {
            if (o.getCodigo().equals(codigo)) {
                cargarEnFormulario(o);
                return;
            }
        }
        mostrarAlerta("No existe una obra con ese código");
    }


   
    //                           LISTAR
    
    /** Muestra la lista completa en la tabla. */
    @FXML
    public void accionListar() {
        tabla.setItems(lista);
    }


   
    //                         MODIFICAR
    
    /**
     * Modifica una obra existente según el código ingresado.
     */
    @FXML
    public void accionModificar() {

        String codigo = txtCodigo.getText();

        for (int i = 0; i < lista.size(); i++) {
            if (lista.get(i).getCodigo().equals(codigo)) {

                Artista artista = new Artista("A-" + codigo, txtDirector.getText(), "");

                Obra obra;

                if ("Pintura".equals(cmbTipo.getValue())) {
                    obra = new Pintura(codigo, txtTitulo.getText(), txtAnio.getText(),
                            txtDuracion.getText(), artista, txtGenero.getText());
                } else {
                    obra = new Escultura(codigo, txtTitulo.getText(), txtAnio.getText(),
                            txtDuracion.getText(), artista, txtTemporadas.getText());
                }

                lista.set(i, obra);
                return;
            }
        }

        mostrarAlerta("No se encontró la obra para modificar.");
    }


   
    //                           ELIMINAR
    
    /** Elimina una obra según su código. */
    @FXML
    public void accionEliminar() {
        String codigo = txtCodigo.getText();
        lista.removeIf(o -> o.getCodigo().equals(codigo));
    }


    
    //              SERIALIZAR / DESERIALIZAR (FUNCIONALES)
   

    /**
     * Serializa la lista completa de obras en un archivo.
     */
    @FXML
    public void accionSerializar() {
        try (ObjectOutputStream out = new ObjectOutputStream(new FileOutputStream("obras.dat"))) {

            out.writeObject(lista.stream().toList());

            mostrarAlerta("Datos serializados correctamente.");

        } catch (Exception e) {
            mostrarAlerta("Error al serializar: " + e.getMessage());
        }
    }

    /**
     * Deserializa la información previamente guardada y la carga en la lista.
     */
    @FXML
    public void accionDeserializar() {
        try (ObjectInputStream in = new ObjectInputStream(new FileInputStream("obras.dat"))) {

            List<Obra> datos = (List<Obra>) in.readObject();
            lista.setAll(datos);

            mostrarAlerta("Datos cargados correctamente.");

        } catch (Exception e) {
            mostrarAlerta("Error al deserializar: " + e.getMessage());
        }
    }


   
    //                            APOYO
    
    /** Limpia todos los campos del formulario. */
    private void limpiarCampos() {
        txtCodigo.clear();
        txtTitulo.clear();
        txtAnio.clear();
        txtDuracion.clear();
        txtDirector.clear();
        txtGenero.clear();
        txtTemporadas.clear();
        cmbTipo.getSelectionModel().clearSelection();
    }

    /**
     * Carga la información de una obra en los campos del formulario.
     *
     * @param o Obra a cargar
     */
    private void cargarEnFormulario(Obra o) {

        txtCodigo.setText(o.getCodigo());
        txtTitulo.setText(o.getTitulo());
        txtAnio.setText(o.getFechaCreacion());
        txtDuracion.setText(o.getDimensiones());
        txtDirector.setText(o.getArtista().getNombre());
        cmbTipo.setValue(o instanceof Pintura ? "Pintura" : "Escultura");

        if (o instanceof Pintura) {
            txtGenero.setText(((Pintura) o).getTecnica());
            txtTemporadas.clear();
        } else {
            txtTemporadas.setText(((Escultura) o).getMaterial());
            txtGenero.clear();
        }
    }

    /**
     * Muestra un cuadro de diálogo con un mensaje informativo.
     *
     * @param msg Mensaje a mostrar
     */
    private void mostrarAlerta(String msg) {
        Alert a = new Alert(Alert.AlertType.INFORMATION);
        a.setHeaderText(null);
        a.setContentText(msg);
        a.show();
    }
}
